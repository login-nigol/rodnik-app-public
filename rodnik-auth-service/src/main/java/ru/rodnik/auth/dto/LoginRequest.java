package ru.rodnik.auth.dto;

import jakarta.validation.constraints.NotBlank;

// Запрос на вход в систему
public record LoginRequest(

        @NotBlank(message = "Логин не может быть пустым")
        String login,

        @NotBlank(message = "Пароль не может быть пустым")
        String password
) {}
