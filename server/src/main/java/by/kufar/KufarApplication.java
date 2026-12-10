package by.kufar;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Точка входа серверного приложения.
 * Аннотация SpringBootApplication включает сканирование компонентов,
 * автонастройку Spring и регистрацию конфигурации приложения.
 */
@SpringBootApplication
public class KufarApplication {
    // Запуск создает Spring-контекст, находит компоненты и создает embedded HTTP-сервер.
    public static void main(String[] args) {
        SpringApplication.run(KufarApplication.class, args);
    }
}
