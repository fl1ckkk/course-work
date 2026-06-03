package ua.opnu.labwork2.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        // 1. Назва системи (згідно з твоїм індивідуальним варіантом)
                        .title("Система керування службою доставки замовлень (Delivery Service API)")

                        // 2. Версія API (суворо 1.0.0, як у завданні)
                        .version("1.0.0")

                        // 3. Розгорнутий опис (що вміє робити система, які технології використовує)
                        .description("REST API для автоматизації процесів логістики та доставки замовлень. " +
                                "Сервіс забезпечує повний життєвий цикл керування замовленнями (створення, оновлення статусів, " +
                                "прив'язка до клієнтів та кур'єрів). Реалізовано на базі Spring Boot 3, Spring Data JPA, " +
                                "бази даних PostgreSQL, з інтегрованою суворою валідацією бізнес-правил (Jakarta Validation) " +
                                "та централізованою обробкою винятків через ControllerAdvice.")

                        // 4. Контактні дані розробника (кафедра, email)
                        .contact(new Contact()
                                .name("Каменщик Станіслав Геннадійович, група АІ-244, Кафедра ІКС")
                                .email("stas.kamenshik@gmail.com")));
    }
}
