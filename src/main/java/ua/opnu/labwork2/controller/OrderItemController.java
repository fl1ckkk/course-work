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
import ua.opnu.labwork2.dto.OrderItemCreateRequest;
import ua.opnu.labwork2.dto.OrderItemResponse;
import ua.opnu.labwork2.dto.OrderItemUpdateRequest;
import ua.opnu.labwork2.dto.ApiErrorResponse;
import ua.opnu.labwork2.model.OrderItem;
import ua.opnu.labwork2.service.OrderItemService;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/order-items")
@Tag(name = "Вміст замовлень", description = "Управління конкретними товарними позиціями всередині чеків")
public class OrderItemController {

    @Autowired
    private OrderItemService orderItemService;

    @GetMapping
    @Operation(summary = "Отримати всі позиції з замовлень", description = "Повертає список усіх замовлених товарів.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Успішно отримано",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = OrderItemResponse.class)))
    })
    public ResponseEntity<List<OrderItemResponse>> getAll() {
        List<OrderItemResponse> responses = orderItemService.getAllItems().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(responses);
    }

    @PostMapping
    @Operation(summary = "Додати товарну позицію", description = "Створює новий елемент вмісту замовлення.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Позицію успішно додано",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = OrderItemResponse.class))),
            @ApiResponse(responseCode = "400", description = "Невірна кількість товару (менше або дорівнює 0)",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<OrderItemResponse> createOrderItem(@Valid @RequestBody OrderItemCreateRequest request) {
        OrderItem item = new OrderItem();
        item.setQuantity(request.getQuantity());

        OrderItem saved = orderItemService.saveItem(item);
        return ResponseEntity.ok(mapToResponse(saved));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Змінити кількість товару в позиції", description = "Оновлює кількість одиниць товару.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Позицію успішно оновлено",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = OrderItemResponse.class))),
            @ApiResponse(responseCode = "404", description = "Елемент замовлення з таким ID не знайдено",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<OrderItemResponse> updateOrderItem(@PathVariable Long id, @Valid @RequestBody OrderItemUpdateRequest request) {
        OrderItem item = orderItemService.getItemById(id);
        if (item == null) {
            return ResponseEntity.notFound().build();
        }

        item.setQuantity(request.getQuantity());

        OrderItem updated = orderItemService.saveItem(item);
        return ResponseEntity.ok(mapToResponse(updated));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Знайти позицію за ID", description = "Шукає конкретну товарну позицію за її ID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Позицію знайдено",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = OrderItemResponse.class))),
            @ApiResponse(responseCode = "404", description = "Запис з таким ID відсутній",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<OrderItemResponse> getById(@PathVariable Long id) {
        OrderItem item = orderItemService.getItemById(id);
        return item != null ? ResponseEntity.ok(mapToResponse(item)) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Видалити позицію з замовлення", description = "Повністю видаляє вибрану позицію.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Позицію успішно видалено")
    })
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        orderItemService.deleteItem(id);
        return ResponseEntity.noContent().build();
    }

    private OrderItemResponse mapToResponse(OrderItem item) {
        OrderItemResponse res = new OrderItemResponse();
        res.setId(item.getId());
        res.setQuantity(item.getQuantity());
        return res;
    }
}
