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

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse register(@Valid @RequestBody RegisterRequest request) { return users.register(request); }

    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest request) {
        var user = users.authenticate(request.login(), request.password());
        return new LoginResponse(jwt.generate(user), users.get(user.getId()));
    }
}
