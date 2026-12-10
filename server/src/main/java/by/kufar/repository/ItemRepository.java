package by.kufar.repository;

import by.kufar.model.Item;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Репозиторий объявлений.
 * JpaRepository предоставляет готовые CRUD-операции и сортировку без реализации SQL вручную.
 */
public interface ItemRepository extends JpaRepository<Item, Long> {}
