package ru.rodnik.auth.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import ru.rodnik.auth.repository.UserRepository;
import ru.rodnik.auth.dto.RegisterRequest;
import ru.rodnik.auth.security.JwtService;
import ru.rodnik.auth.dto.AuthResponse;
import ru.rodnik.auth.dto.LoginRequest;
import ru.rodnik.auth.entity.User;
import ru.rodnik.auth.enums.Role;

// Сервис авторизации — вся бизнес-логика регистрации и входа
@Slf4j
@Service
@RequiredArgsConstructor
public class AuthService {

    // Репозиторий — работа с таблицей shop_users в БД
    private final UserRepository userRepository;

    // BCrypt кодировщик паролей — настроен в SecurityConfig
    // Никогда не храним пароль в открытом виде — только хэш
    private final PasswordEncoder passwordEncoder;

    // JWT сервис — генерация и валидация токенов
    private final JwtService jwtService;

    // Менеджер аутентификации Spring Security
    // Используется для проверки логин/пароль при входе
    private final AuthenticationManager authenticationManager;

    // === РЕГИСТРАЦИЯ ===
    public AuthResponse register(RegisterRequest request) {

        // Проверяем уникальность логина — два пользователя с одним логином недопустимы
        if (userRepository.existsByLogin(request.login())) {
            throw new RuntimeException("Логин уже занят: " + request.login());
        }

        // Проверяем уникальность email
        if (userRepository.existsByEmail(request.email())) {
            throw new RuntimeException("Email уже занят: " + request.email());
        }

        // Создаём сущность пользователя
        User user = new User();
        user.setLogin(request.login());
        user.setEmail(request.email());

        // Шифруем пароль через BCrypt перед сохранением в БД
        // BCrypt генерирует уникальную соль для каждого пароля
        user.setPassword(passwordEncoder.encode(request.password()));

        // Роль по умолчанию — покупатель
        // Фермер/Админ назначаются отдельно
        user.setRole(Role.ROLE_USER);

        // Сохраняем пользователя в БД
        // created_at проставится автоматически через @PrePersist в User
        userRepository.save(user);
        log.info("Зарегистрирован новый пользователь: {}", user.getLogin());

        // Сразу генерируем токен — пользователь залогинен после регистрации
        String token = jwtService.generateToken(user.getLogin());
        return new AuthResponse(token, user.getLogin(), user.getRole().name());
    }

    // === ВХОД ===
    public AuthResponse login(LoginRequest request) {

        // Передаём логин и пароль в Spring Security
        // AuthenticationManager сам:
        // 1. Загружает пользователя через UserDetailsServiceImpl
        // 2. Сравнивает пароли через BCrypt
        // 3. Если неверно — бросает BadCredentialsException
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.login(),
                        request.password()
                )
        );

        // Если дошли сюда — аутентификация прошла успешно
        User user = userRepository.findByLogin(request.login())
                .orElseThrow(() -> new RuntimeException("Пользователь не найден"));

        log.info("Пользователь вошёл в систему: {}", user.getLogin());

        // Генерируем JWT токен и возвращаем клиенту
        String token = jwtService.generateToken(user.getLogin());
        return new AuthResponse(token, user.getLogin(), user.getRole().name());
    }
}
