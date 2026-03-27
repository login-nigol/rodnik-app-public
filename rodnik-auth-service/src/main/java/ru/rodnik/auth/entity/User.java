package ru.rodnik.auth.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import ru.rodnik.auth.enums.Role;

import java.time.LocalDateTime;

// Сущность пользователя — маппится на таблицу shop_users
@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "shop_users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Логин — уникальный, используется для входа
    @Column(nullable = false, unique = true, length = 50)
    private String login;

    @Column(nullable = false, unique = true, length = 100)
    private String email;

    // Пароль хранится в зашифрованном виде (BCrypt)
    @Column(nullable = false)
    private String password;

    // Роль пользователя — строкой в БД
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Role role = Role.ROLE_USER;

    // Дата регистрации — проставляется автоматически
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}
