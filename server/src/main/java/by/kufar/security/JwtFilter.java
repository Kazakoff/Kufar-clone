package by.kufar.security;

import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;
import java.util.List;

@Component
/**
 * HTTP-фильтр JWT-аутентификации.
 * Выполняется для каждого запроса и извлекает пользователя из заголовка Authorization.
 * При отсутствии или ошибке токена запрос продолжает обработку как анонимный.
 */
public class JwtFilter extends OncePerRequestFilter {
    private final JwtService jwtService;
    public JwtFilter(JwtService jwtService) { this.jwtService = jwtService; }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws ServletException, IOException {
        String header = request.getHeader("Authorization");
        if (header != null && header.startsWith("Bearer ")) {
            try {
                /*
                 * token извлекается после префикса Bearer.
                 * Если подпись неверна или срок действия истек, токен считается недействительным.
                 */
                Claims claims = jwtService.parse(header.substring(7));
                // Числовой userId становится principal для удобного использования в контроллерах.
                var auth = new UsernamePasswordAuthenticationToken(
                        claims.get("userId", Number.class).longValue(),
                        null,
                        List.of(new SimpleGrantedAuthority("ROLE_" + claims.get("role", String.class))));
                SecurityContextHolder.getContext().setAuthentication(auth);
            } catch (RuntimeException ignored) {
                SecurityContextHolder.clearContext();
            }
        }
        chain.doFilter(request, response);
    }
}
