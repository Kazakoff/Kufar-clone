package by.kufar.controller;

import by.kufar.dto.UserResponse;
import by.kufar.model.AppUser;
import by.kufar.security.JwtService;
import by.kufar.service.UserService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class AuthControllerEndpointTest {

    private UserService users;
    private JwtService jwt;
    private MockMvc mockMvc;
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        users = mock(UserService.class);
        jwt = mock(JwtService.class);
        objectMapper = new ObjectMapper();
        AuthController controller = new AuthController(users, jwt);
        mockMvc = MockMvcBuilders.standaloneSetup(controller)
                .setControllerAdvice(new ApiExceptionHandler())
                .build();
    }

    @Test
    void registerReturns201AndCreatedUser() throws Exception {
        String body = """
                {
                  "login": "alex",
                  "password": "password1",
                  "email": "alex@example.com",
                  "firstName": "Alex"
                }
                """;
        when(users.register(any())).thenReturn(userResponse());

        mockMvc.perform(post("/api/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(7))
                .andExpect(jsonPath("$.login").value("alex"))
                .andExpect(jsonPath("$.email").value("alex@example.com"));

        verify(users).register(any());
    }

    @Test
    void registerWithBlankLoginReturns400ValidationProblem() throws Exception {
        String body = """
                {
                  "login": "",
                  "password": "password1",
                  "email": "alex@example.com"
                }
                """;

        mockMvc.perform(post("/api/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.title").value("Bad Request"))
                .andExpect(jsonPath("$.errors[0].field").value("login"));
    }

    @Test
    void loginReturns200WithTokenAndUser() throws Exception {
        AppUser user = new AppUser();
        user.setId(7L);
        user.setLogin("alex");
        user.setRole("USER");
        UserResponse response = userResponse();
        when(users.authenticate("alex", "password1")).thenReturn(user);
        when(jwt.generate(user)).thenReturn("jwt-token");
        when(users.get(7L)).thenReturn(response);

        String body = objectMapper.writeValueAsString(
                new by.kufar.dto.LoginRequest("alex", "password1"));

        mockMvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.token").value("jwt-token"))
                .andExpect(jsonPath("$.user.id").value(7))
                .andExpect(jsonPath("$.user.login").value("alex"));
    }

    @Test
    void loginWithInvalidCredentialsReturns401() throws Exception {
        String body = """
                {
                  "login": "alex",
                  "password": "wrong-password"
                }
                """;
        when(users.authenticate("alex", "wrong-password"))
                .thenThrow(new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid login or password"));

        mockMvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.detail").value("Invalid login or password"))
                .andExpect(jsonPath("$.path").value("/api/auth/login"));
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
