package by.kufar.repository;

import by.kufar.model.Item;
import org.springframework.data.jpa.repository.JpaRepository;

// Базовый CRUD-репозиторий Spring Data JPA для сущностей объявлений.
public interface ItemRepository extends JpaRepository<Item, Long> {}
