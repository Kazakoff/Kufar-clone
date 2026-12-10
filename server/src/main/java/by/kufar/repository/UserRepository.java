package by.kufar.repository;

import by.kufar.model.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<AppUser, Long> {
    // Derived-query методы Spring Data создают SQL-запросы по именам методов.
    Optional<AppUser> findByLogin(String login);
    boolean existsByLogin(String login);
    boolean existsByEmail(String email);
}
