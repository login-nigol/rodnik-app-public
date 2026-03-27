package ru.rodnik.auth.dto;

// Ответ сервера после успешной авторизации
public record AuthResponse (

        // JWT токен для последующих запросов
        String token,

        // Логин пользователя
        String login,

        // Роль пользователя
        String role
) {}
