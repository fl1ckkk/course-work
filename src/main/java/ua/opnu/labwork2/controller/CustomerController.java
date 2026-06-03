package ua.opnu.labwork2.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ua.opnu.labwork2.dto.CustomerCreateRequest;
import ua.opnu.labwork2.dto.CustomerResponse;
import ua.opnu.labwork2.dto.CustomerUpdateRequest;
import ua.opnu.labwork2.dto.DeliveryOrderResponse;
import ua.opnu.labwork2.dto.ApiErrorResponse; // ПРАВИЛЬНИЙ ІМПОРТ З ПАКЕТУ DTO
import ua.opnu.labwork2.model.Customer;
import ua.opnu.labwork2.service.CustomerService;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/customers")
@Tag(name = "Клієнти", description = "Управління профілями користувачів, перевірка унікальних даних та контроль зв'язаних замовлень")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @GetMapping
    @Operation(
            summary = "Отримати всіх клієнтів",
            description = "Повертає повний список зареєстрованих у системі клієнтів у вигляді списку об'єктів CustomerResponse."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Успішне отримання списку",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = CustomerResponse.class)))
    })
    public ResponseEntity<List<CustomerResponse>> getAll() {
        List<CustomerResponse> responses = customerService.getAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(responses);
    }

    @PostMapping
    @Operation(
            summary = "Реєстрація нового клієнта",
            description = "Створює новий профіль клієнта в базі даних. **Перевіряє бізнес-правила:** " +
                    "Email та номер телефону мають проходити базову валідацію форматів на рівні DTO (Правило №1)."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Клієнта успішно створено",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = CustomerResponse.class))),
            @ApiResponse(responseCode = "400", description = "Помилка валідації полів (невірний формат пошти чи телефону)",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<CustomerResponse> create(@Valid @RequestBody CustomerCreateRequest request) {
        Customer customer = new Customer();
        customer.setFirstName(request.getFirstName());
        customer.setLastName(request.getLastName());
        customer.setEmail(request.getEmail());
        customer.setPhone(request.getPhone());

        Customer saved = customerService.save(customer);
        return ResponseEntity.ok(mapToResponse(saved));
    }

    @PutMapping("/{id}")
    @Operation(
            summary = "Оновити дані клієнта",
            description = "Модифікує особисті дані клієнта за його ID. " +
                    "Якщо клієнта з таким ID не існує — генерує помилку 404 Not Found."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Дані клієнта успішно оновлено",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = CustomerResponse.class))),
            @ApiResponse(responseCode = "404", description = "Клієнта з таким ID не знайдено в системі",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<CustomerResponse> update(@PathVariable Long id, @Valid @RequestBody CustomerUpdateRequest request) {
        Customer customer = customerService.getById(id);
        if (customer == null) {
            throw new ua.opnu.labwork2.exception.ResourceNotFoundException("Клієнта з таким ID не знайдено");
        }
        customer.setFirstName(request.getFirstName());
        customer.setLastName(request.getLastName());
        customer.setEmail(request.getEmail());
        customer.setPhone(request.getPhone());

        Customer updated = customerService.save(customer);
        return ResponseEntity.ok(mapToResponse(updated));
    }

    @GetMapping("/{id}/orders")
    @Operation(
            summary = "Отримати замовлення конкретного клієнта",
            description = "Шукає в базі даних та повертає повний список замовлень, які закріплені за цим клієнтом."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Список замовлень успішно отримано",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = DeliveryOrderResponse.class))),
            @ApiResponse(responseCode = "404", description = "Клієнта не знайдено",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<List<DeliveryOrderResponse>> getCustomerOrders(@PathVariable Long id) {
        var orders = customerService.getOrdersByCustomerId(id);
        if (orders == null) return ResponseEntity.notFound().build();

        List<DeliveryOrderResponse> orderResponses = orders.stream()
                .map(order -> {
                    DeliveryOrderResponse res = new DeliveryOrderResponse();
                    res.setId(order.getId());
                    res.setOrderDate(order.getOrderDate());
                    res.setStatus(order.getStatus());
                    res.setDeliveryAddress(order.getDeliveryAddress());
                    return res;
                }).collect(Collectors.toList());

        return ResponseEntity.ok(orderResponses);
    }

    @DeleteMapping("/{id}")
    @Operation(
            summary = "Видалити клієнта з системи",
            description = "Видаляє профіль клієнта за його ID. **Перевіряє бізнес-правила (Правило №4):** " +
                    "Заборонено видаляться клієнта, якщо у нього є хоча б одне активне замовлення в статусі **PENDING**. " +
                    "У такому разі система поверне статус 409 Conflict."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Клієнта успішно видалено (No Content)"),
            @ApiResponse(responseCode = "404", description = "Клієнта з таким ID не знайдено",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "Заборонено видаляти клієнта з активними замовленнями (Правило №4)",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        customerService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    private CustomerResponse mapToResponse(Customer customer) {
        CustomerResponse res = new CustomerResponse();
        res.setId(customer.getId());
        res.setFirstName(customer.getFirstName());
        res.setLastName(customer.getLastName());
        res.setEmail(customer.getEmail());
        res.setPhone(customer.getPhone());
        return res;
    }
}
