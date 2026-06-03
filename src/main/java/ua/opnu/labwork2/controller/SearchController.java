package ua.opnu.labwork2.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Tag(name = "Пошуковий сервіс", description = "Глобальний пошук по базі даних за ключовими словами")
public class SearchController {

    @GetMapping("/search/orders")
    @Operation(summary = "Пошук замовлень", description = "Шукає замовлення в базі даних за адресою, статусом або датою.")
    public ResponseEntity<String> searchOrders(@RequestParam String query) {
        return ResponseEntity.ok("Search orders for: " + query + " OK");
    }

    @GetMapping("/search/customers")
    @Operation(summary = "Пошук клієнтів", description = "Знаходить клієнтів за ім'ям, прізвищем, email або номером телефону.")
    public ResponseEntity<String> searchCustomers(@RequestParam String query) {
        return ResponseEntity.ok("Search customers for: " + query + " OK");
    }

    @GetMapping("/search/couriers")
    @Operation(summary = "Пошук кур'єрів", description = "Шукає кур'єрів за ПІБ або типом транспортного засобу.")
    public ResponseEntity<String> searchCouriers(@RequestParam String query) {
        return ResponseEntity.ok("Search couriers for: " + query + " OK");
    }
}
