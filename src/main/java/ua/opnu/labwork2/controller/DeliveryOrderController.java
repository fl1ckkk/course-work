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
import ua.opnu.labwork2.dto.DeliveryOrderCreateRequest;
import ua.opnu.labwork2.dto.DeliveryOrderUpdateRequest;
import ua.opnu.labwork2.dto.DeliveryOrderResponse;
import ua.opnu.labwork2.dto.ApiErrorResponse;
import ua.opnu.labwork2.model.DeliveryOrder;
import ua.opnu.labwork2.model.Customer;
import ua.opnu.labwork2.service.DeliveryOrderService;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/orders")
@Tag(name = "Замовлення доставки", description = "Взаємодія з сутностями замовлень, перевірка лімітів, дублікатів та дат")
public class DeliveryOrderController {

    @Autowired
    private DeliveryOrderService orderService;

    @GetMapping
    @Operation(summary = "Отримати всі замовлення", description = "Повертає повний список замовлень.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Успішне отримання списку",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = DeliveryOrderResponse.class)))
    })
    public ResponseEntity<List<DeliveryOrderResponse>> getAll() {
        List<DeliveryOrderResponse> responses = orderService.getAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(responses);
    }

    @PostMapping
    @Operation(
            summary = "Створити нове замовлення",
            description = "Реєструє замовлення для клієнта з перевіркою бізнес-правил №2, №3 та №5."
    )
    // ДОКУМЕНТУЄМО СЦЕНАРІЇ ВІДПОВІДЕЙ (Контракт API)
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Замовлення успішно створено",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = DeliveryOrderResponse.class))),
            @ApiResponse(responseCode = "400", description = "Помилка валідації або дата в майбутньому (Правило №5)",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Клієнта з таким ID не існує в базі (Правило №2)",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "У клієнта вже є активне замовлення на цю адресу (Правило №3)",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<DeliveryOrderResponse> create(
            @Valid @RequestBody DeliveryOrderCreateRequest request,
            @RequestParam Long customerId) {

        DeliveryOrder order = new DeliveryOrder();
        order.setOrderDate(request.getOrderDate());
        order.setStatus(request.getStatus());
        order.setDeliveryAddress(request.getDeliveryAddress());

        Customer customer = new Customer();
        customer.setId(customerId);
        order.setCustomer(customer);

        DeliveryOrder saved = orderService.save(order);
        return ResponseEntity.ok(mapToResponse(saved));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Оновити існуюче замовлення")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Замовлення успішно оновлено",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = DeliveryOrderResponse.class))),
            @ApiResponse(responseCode = "404", description = "Замовлення або клієнта не знайдено",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<DeliveryOrderResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody DeliveryOrderUpdateRequest request,
            @RequestParam(required = false) Long customerId) {

        DeliveryOrder order = orderService.getById(id);
        if (order == null) {
            return ResponseEntity.notFound().build();
        }

        order.setOrderDate(request.getOrderDate());
        order.setStatus(request.getStatus());
        order.setDeliveryAddress(request.getDeliveryAddress());

        if (customerId != null) {
            Customer customer = new Customer();
            customer.setId(customerId);
            order.setCustomer(customer);
        }

        DeliveryOrder updated = orderService.save(order);
        return ResponseEntity.ok(mapToResponse(updated));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Знайти замовлення за ID", description = "Шукає конкретне замовлення доставки.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Замовлення знайдено",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = DeliveryOrderResponse.class))),
            @ApiResponse(responseCode = "404", description = "Замовлення з таким ID відсутнє в базі даних",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<DeliveryOrderResponse> getById(@PathVariable Long id) {
        DeliveryOrder order = orderService.getById(id);
        return order != null ? ResponseEntity.ok(mapToResponse(order)) : ResponseEntity.notFound().build();
    }

    private DeliveryOrderResponse mapToResponse(DeliveryOrder order) {
        DeliveryOrderResponse res = new DeliveryOrderResponse();
        res.setId(order.getId());
        res.setOrderDate(order.getOrderDate());
        res.setStatus(order.getStatus());
        res.setDeliveryAddress(order.getDeliveryAddress());
        return res;
    }
}
