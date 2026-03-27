package ru.rodnik.auth.security;

import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import javax.crypto.SecretKey;
import java.util.Date;

// Сервис для работы с JWT токенами
@Slf4j
@Service
public class JwtService {

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration}")
    private long expiration;

    // Генерация токена по логину пользователя
    public String generateToken(String login) {
        return Jwts.builder()
                .subject(login)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + expiration))
                .signWith(getKey())
                .compact();
    }

    // Извлечь логин из токена
    public String extractLogin(String token) {
        return getClaims(token).getSubject();
    }

    // Проверить валидность токена
    public boolean isTokenValid(String token, String login) {
        try {
            return extractLogin(token).equals(login) && !isTokenExpired(token);
        } catch (Exception e) {
            log.warn("Невалидный токен: {}", e.getMessage());
            return false;
        }
    }

    // Проверить истёк ли токен
    private boolean isTokenExpired(String token) {
        return getClaims(token).getExpiration().before(new Date());
    }

    // Получить все claims из токена
    private Claims getClaims(String token) {
        return Jwts.parser()
                .verifyWith(getKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    // Получить ключ подписи из секрета
    private SecretKey getKey() {
        return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }
}
