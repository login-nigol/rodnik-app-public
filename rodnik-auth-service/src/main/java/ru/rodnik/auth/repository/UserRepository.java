package ru.rodnik.auth.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.rodnik.auth.entity.User;

import java.util.Optional;

// Репозиторий для работы с таблицей shop_users
@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Найти пользователя по логину (для авторизации)
    Optional<User> findByLogin(String login);

    // Проверить существование логина (для регистрации)
    boolean existsByLogin(String login);

    // Проверить существование email (для регистрации)
    boolean existsByEmail(String email);
}
