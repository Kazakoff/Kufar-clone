package by.kufar;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class KufarApplication {
    // Точка входа Spring Boot: запускает контейнер приложения и сканирует компоненты пакета by.kufar.
    public static void main(String[] args) {
        SpringApplication.run(KufarApplication.class, args);
    }
}
