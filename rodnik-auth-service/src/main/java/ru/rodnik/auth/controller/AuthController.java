package ru.rodnik.auth.controller;

import lombok.RequiredArgsConstructor;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

import ru.rodnik.auth.dto.RegisterRequest;
import ru.rodnik.auth.service.AuthService;
import ru.rodnik.auth.dto.AuthResponse;
import ru.rodnik.auth.dto.LoginRequest;

// REST контроллер авторизации
// Все эндпоинты открыты — настроено в SecurityConfig (/api/auth/**)
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    // Сервис авторизации — вся логика там
    private final AuthService authService;

    // POST /api/auth/register
    // Регистрация нового пользователя
    // @Valid — запускает валидацию из RegisterRequest (NotBlank, Size, Email)
    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@RequestBody @Valid RegisterRequest request) {
        // 201 Created — ресурс создан
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(authService.register(request));
    }

    // POST /api/auth/login
    // Вход в систему — возвращает JWT токен
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody @Valid LoginRequest request) {
        // 200 OK — успешная аутентификация
        return ResponseEntity.ok(authService.login(request));
    }
}
