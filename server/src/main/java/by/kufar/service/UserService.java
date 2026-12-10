package by.kufar.service;

import by.kufar.dto.RegisterRequest;
import by.kufar.dto.UserResponse;
import by.kufar.mapper.UserMapper;
import by.kufar.model.AppUser;
import by.kufar.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
/**
 * Бизнес-логика работы с пользователями.
 * Отвечает за регистрацию, проверку уникальности, получение пользователя и проверку пароля.
 * Слой UserService отделяет контроллеры от непосредственной работы с репозиторием.
 */
public class UserService {
    private final UserRepository users;
    private final UserMapper mapper;
    private final PasswordEncoder encoder;

    public UserService(UserRepository users, UserMapper mapper, PasswordEncoder encoder) {
        this.users = users;
        this.mapper = mapper;
        this.encoder = encoder;
    }

    /**
     * Выполняет регистрацию пользователя.
     * 1. Нормализует необязательный email.
     * 2. Проверяет занятость логина и email.
     * 3. Преобразует DTO в entity.
     * 4. Хеширует пароль BCrypt.
     * 5. Сохраняет пользователя и возвращает публичный DTO.
     */
    public UserResponse register(RegisterRequest request) {
        // Пустой email не сохраняется: поле должно оставаться nullable для пользователей без адреса.
        String email = request.email() == null || request.email().isBlank() ? null : request.email().trim();
        // Конфликт обнаруживается до сохранения, чтобы сохранить уникальные login/email.
        if (users.existsByLogin(request.login()) || (email != null && users.existsByEmail(email)))
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Login or email is already registered");
        AppUser user = mapper.toEntity(request);
        user.setEmail(email);
        // Пароль никогда не сохраняется в открытом виде: используется BCrypt через PasswordEncoder.
        user.setPassword(encoder.encode(request.password()));
        return mapper.toResponse(users.save(user));
    }

    public UserResponse get(Long id) {
        // findById возвращает Optional, поэтому отсутствующая сущность обрабатывается явно.
        return mapper.toResponse(users.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found")));
    }

    public AppUser getEntity(Long id) {
        // Метод нужен сервисам, которым требуется сама JPA-сущность для установки связей.
        return users.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
    }

    public AppUser authenticate(String login, String password) {
        /*
         * Сначала находится хеш пользователя по логину.
         * Затем PasswordEncoder сравнивает введенный пароль с BCrypt-хешем.
         * Для неверного логина или пароля возвращается одна и та же ошибка,
         * чтобы не раскрывать, какая именно часть данных была неверной.
         */
        AppUser user = users.findByLogin(login).orElse(null);
        // Не раскрываем, существует ли логин: одинаковое сообщение используется для всех ошибок входа.
        if (user == null || !encoder.matches(password, user.getPassword()))
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid login or password");
        return user;
    }
}
