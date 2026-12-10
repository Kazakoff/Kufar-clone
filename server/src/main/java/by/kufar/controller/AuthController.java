package by.kufar.controller;

import by.kufar.dto.*;
import by.kufar.security.JwtService;
import by.kufar.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
/**
 * REST-контроллер регистрации и входа.
 * Принимает только HTTP-запросы и делегирует проверку данных сервисному слою.
 */
public class AuthController {
    private final UserService users;
    private final JwtService jwt;
    public AuthController(UserService users, JwtService jwt) { this.users = users; this.jwt = jwt; }

    /**
     * Регистрирует нового пользователя.
     * @Valid проверяет поля DTO до входа в метод.
     * Успешный ответ получает статус 201 Created из ResponseStatus.
     */
    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse register(@Valid @RequestBody RegisterRequest request) { return users.register(request); }

    // Вход проверяет пароль и возвращает JWT вместе с публичными данными пользователя.
    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest request) {
        /*
         * authenticate проверяет хеш пароля.
         * jwt.generate получает уже подтвержденный объект пользователя и формирует Bearer-токен.
         * users.get возвращает отдельный DTO без служебного поля password.
         */
        var user = users.authenticate(request.login(), request.password());
        return new LoginResponse(jwt.generate(user), users.get(user.getId()));
    }
}
