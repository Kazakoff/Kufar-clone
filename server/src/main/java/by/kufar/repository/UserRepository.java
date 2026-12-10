package by.kufar.repository;

import by.kufar.model.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<AppUser, Long> {
    /**
     * Derived-query метод: Spring Data JPA автоматически создает запрос по имени findByLogin.
     * Optional используется для безопасной обработки отсутствующей записи.
     */
    Optional<AppUser> findByLogin(String login);
    boolean existsByLogin(String login);
    boolean existsByEmail(String email);
}
