package by.kufar.security;

import by.kufar.model.AppUser;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Service
/**
 * Сервис выпуска и проверки JWT-токенов.
 * Токен подписывается симметричным секретом HMAC и содержит данные,
 * необходимые для восстановления пользователя в JwtFilter.
 */
public class JwtService {
    private final SecretKey key;

    public JwtService(@Value("${app.jwt-secret}") String secret) {
        byte[] bytes = secret.getBytes(StandardCharsets.UTF_8);
        // Короткий ключ небезопасен для HMAC-подписи и отклоняется при старте приложения.
        if (bytes.length < 32) throw new IllegalArgumentException("JWT_SECRET must be at least 32 bytes");
        key = Keys.hmacShaKeyFor(bytes);
    }

    public String generate(AppUser user) {
        // Claims содержат идентификатор и роль для последующей установки Authentication.
        return Jwts.builder()
                .subject(user.getLogin())
                .claim("userId", user.getId())
                .claim("login", user.getLogin())
                .claim("role", user.getRole())
                .issuedAt(new Date())
                // Токен действителен в течение суток.
                .expiration(new Date(System.currentTimeMillis() + 86_400_000))
                .signWith(key)
                .compact();
    }

    public Claims parse(String token) {
        return Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getPayload();
    }
}
