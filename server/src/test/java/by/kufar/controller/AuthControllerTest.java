package by.kufar.controller;

import by.kufar.dto.LoginRequest;
import by.kufar.dto.LoginResponse;
import by.kufar.dto.RegisterRequest;
import by.kufar.dto.UserResponse;
import by.kufar.model.AppUser;
import by.kufar.security.JwtService;
import by.kufar.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AuthControllerTest {

    @Mock
    private UserService users;

    @Mock
    private JwtService jwt;

    private AuthController controller;

    @BeforeEach
    void setUp() {
        controller = new AuthController(users, jwt);
    }

    @Test
    void registerDelegatesRequestAndReturnsResponse() {
        RegisterRequest request = registerRequest();
        UserResponse response = userResponse();
        when(users.register(request)).thenReturn(response);

        assertThat(controller.register(request)).isSameAs(response);
        verify(users).register(request);
    }

    @Test
    void loginAuthenticatesGeneratesTokenAndLoadsUser() {
        LoginRequest request = new LoginRequest("alex", "password1");
        AppUser user = appUser();
        UserResponse response = userResponse();
        when(users.authenticate("alex", "password1")).thenReturn(user);
        when(jwt.generate(user)).thenReturn("jwt-token");
        when(users.get(7L)).thenReturn(response);

        LoginResponse result = controller.login(request);

        assertThat(result).isEqualTo(new LoginResponse("jwt-token", response));
        verify(users).authenticate("alex", "password1");
        verify(jwt).generate(user);
        verify(users).get(7L);
    }

    @Test
    void registerPropagatesConflictFromUserService() {
        RegisterRequest request = registerRequest();
        when(users.register(request))
                .thenThrow(new ResponseStatusException(HttpStatus.CONFLICT, "Login or email is already registered"));

        assertThatThrownBy(() -> controller.register(request))
                .isInstanceOf(ResponseStatusException.class)
                .hasMessageContaining("Login or email is already registered");
        verify(users).register(request);
    }

    @Test
    void loginDoesNotGenerateTokenWhenAuthenticationFails() {
        LoginRequest request = new LoginRequest("alex", "wrong-password");
        when(users.authenticate("alex", "wrong-password"))
                .thenThrow(new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid login or password"));

        assertThatThrownBy(() -> controller.login(request))
                .isInstanceOf(ResponseStatusException.class)
                .hasMessageContaining("Invalid login or password");
        verify(jwt, never()).generate(org.mockito.ArgumentMatchers.any(AppUser.class));
        verify(users, never()).get(org.mockito.ArgumentMatchers.anyLong());
    }

    private RegisterRequest registerRequest() {
        return new RegisterRequest(
                "alex",
                "password1",
                "alex@example.com",
                "Alex",
                "Smith",
                "+375290000000",
                "Minsk",
                "About");
    }

    private AppUser appUser() {
        AppUser user = new AppUser();
        user.setId(7L);
        user.setLogin("alex");
        user.setRole("USER");
        return user;
    }

    private UserResponse userResponse() {
        return new UserResponse(
                7L,
                "alex",
                "alex@example.com",
                "Alex",
                "Smith",
                "+375290000000",
                "Minsk",
                "About",
                LocalDateTime.of(2026, 12, 10, 6, 45));
    }
}
