package by.kufar.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.multipart.MaxUploadSizeExceededException;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
import java.util.Map;

@RestControllerAdvice
/**
 * Глобальный обработчик исключений REST API.
 * RestControllerAdvice перехватывает ошибки контроллеров и возвращает единый
 * ответ формата Problem Details вместо зависящего от сервера текста ошибки.
 */
public class ApiExceptionHandler {
    /**
     * Обрабатывает ошибки Jakarta Validation.
     * Преобразует их в ProblemDetail с HTTP 400 и возвращает отдельный список
     * field/message для каждого поля, которое не прошло проверку.
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    ProblemDetail validation(MethodArgumentNotValidException ex, HttpServletRequest request) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, "Validation failed");
        problem.setProperty("path", request.getRequestURI());
        List<Map<String, String>> errors = ex.getBindingResult().getFieldErrors().stream()
                .map(error -> Map.of("field", error.getField(), "message",
                        error.getDefaultMessage() == null ? "invalid value" : error.getDefaultMessage())).toList();
        problem.setProperty("errors", errors);
        return problem;
    }

    @ExceptionHandler(MaxUploadSizeExceededException.class)
    ProblemDetail uploadTooLarge(MaxUploadSizeExceededException ex, HttpServletRequest request) {
        // Спринг перехватил загрузку до контроллера; ответ приводит размер к лимиту приложения.
        return problem(HttpStatus.BAD_REQUEST, "Image must be 2 MB or smaller", request);
    }

    @ExceptionHandler(ResponseStatusException.class)
    ProblemDetail status(ResponseStatusException ex, HttpServletRequest request) {
        // Состояние и текст исключения сохраняются, чтобы контролируемые ошибки не превращались в 500.
        HttpStatus status = HttpStatus.valueOf(ex.getStatusCode().value());
        return problem(status, ex.getReason() == null ? status.getReasonPhrase() : ex.getReason(), request);
    }

    @ExceptionHandler(Exception.class)
    ProblemDetail unexpected(Exception ex, HttpServletRequest request) {
        // Служебные детали исключения намеренно не возвращаются клиенту.
        return problem(HttpStatus.INTERNAL_SERVER_ERROR, "Unexpected server error", request);
    }

    private ProblemDetail problem(HttpStatus status, String message, HttpServletRequest request) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(status, message);
        problem.setProperty("path", request.getRequestURI());
        return problem;
    }
}
