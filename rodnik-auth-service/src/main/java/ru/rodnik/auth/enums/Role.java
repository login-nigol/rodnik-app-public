package ru.rodnik.auth.enums;

// Роли пользователей системы
public enum Role {
    ROLE_USER,    // покупатель — регистрируется сам
    ROLE_FARMER,  // фермер — назначается администратором
    ROLE_ADMIN    // администратор
}
