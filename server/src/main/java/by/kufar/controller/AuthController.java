package by.kufar.controller;

import by.kufar.dto.*;
import by.kufar.security.JwtService;
import by.kufar.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final UserService users;
    private final JwtService jwt;
    public AuthController(UserService users, JwtService jwt) { this.users = users; this.jwt = jwt; }

    // Создание пользователя: @Valid проверяет ограничения DTO до вызова бизнес-логики.
    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse register(@Valid @RequestBody RegisterRequest request) { return users.register(request); }

    // Вход проверяет пароль и возвращает JWT вместе с публичными данными пользователя.
    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest request) {
        var user = users.authenticate(request.login(), request.password());
        return new LoginResponse(jwt.generate(user), users.get(user.getId()));
    }
}
