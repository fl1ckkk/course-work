package ua.opnu.labwork2.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDateTime;
import java.util.Map;

@Schema(description = "Стандартизована структура відповіді у разі виникнення помилки або порушення бізнес-правил")
public record ApiErrorResponse(
        @Schema(description = "Часовий штамп виникнення помилки", example = "2026-06-03T16:45:12", requiredMode = Schema.RequiredMode.REQUIRED)
        LocalDateTime timestamp,

        @Schema(description = "HTTP-статус код помилки", example = "409", requiredMode = Schema.RequiredMode.REQUIRED)
        int status,

        @Schema(description = "Короткий системний опис категорії помилки", example = "Conflict", requiredMode = Schema.RequiredMode.REQUIRED)
        String error,

        @Schema(description = "Деталізоване повідомлення про причину відмови системи", example = "Заборонено видаляти клієнта з активними замовленнями (Правило №4)", requiredMode = Schema.RequiredMode.REQUIRED)
        String message,

        @Schema(description = "Шлях ендпоінту, на якому стався збій", example = "/customers/1", requiredMode = Schema.RequiredMode.REQUIRED)
        String path,

        @Schema(description = "Мапа розгорнутих помилок валідації полів (якщо є)", example = "{\"email\": \"Невірний формат email\"}")
        Map<String, String> errors
) {}
