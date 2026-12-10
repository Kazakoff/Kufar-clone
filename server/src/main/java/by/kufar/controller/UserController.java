package by.kufar.controller;

import by.kufar.dto.UserResponse;
import by.kufar.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
/**
 * REST-контроллер данных пользователя.
 * Публичный GET по идентификатору и защищенный GET /me используют один сервис.
 */
public class UserController {
    private final UserService users;
    public UserController(UserService users) { this.users = users; }

    // Authentication доступен только для авторизованного пользователя; его principal хранит userId.
    @GetMapping("/me")
    public UserResponse me(Authentication authentication) {
        return users.get(((Number) authentication.getPrincipal()).longValue());
    }

    @GetMapping("/{id}")
    public UserResponse get(@PathVariable Long id) { return users.get(id); }
}
