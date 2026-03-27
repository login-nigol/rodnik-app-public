package ru.rodnik.auth.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

// Запрос на регистрацию нового пользователя
public record RegisterRequest(

    @NotBlank(message = "Логин не может быть пустым")
    @Size(min = 3, max = 50, message = "Логин от 3 до 50 символов")
    String login,

    @NotBlank(message = "Email не может быть пустым")
    @Email(message = "Некорректный email")
    String email,

    @NotBlank(message = "Пароль не может быть пустым")
    @Size(min = 6, message = "Пароль минимум 6 символов")
    String password
) {}
