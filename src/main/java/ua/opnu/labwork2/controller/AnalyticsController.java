package ua.opnu.labwork2.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Tag(name = "Аналітика та звіти", description = "Збір статистичних даних та метрик ефективності служби доставки")
public class AnalyticsController {

    @GetMapping("/analytics/orders/count")
    @Operation(summary = "Загальна кількість замовлень", description = "Повертає сумарну кількість усіх замовлень, що колись були створені в системі.")
    public ResponseEntity<String> getOrdersCount() {
        return ResponseEntity.ok("GET /analytics/orders/count OK");
    }

    @GetMapping("/analytics/customers/count")
    @Operation(summary = "Кількість активних клієнтів", description = "Повертає загальну кількість зареєстрованих користувачів.")
    public ResponseEntity<String> getCustomersCount() {
        return ResponseEntity.ok("GET /analytics/customers/count OK");
    }

    @GetMapping("/analytics/orders/active")
    @Operation(summary = "Кількість замовлень у роботі", description = "Повертає кількість замовлень, які наразі мають статус PENDING або DELIVERY.")
    public ResponseEntity<String> getActiveOrders() {
        return ResponseEntity.ok("GET /analytics/orders/active OK");
    }
}
