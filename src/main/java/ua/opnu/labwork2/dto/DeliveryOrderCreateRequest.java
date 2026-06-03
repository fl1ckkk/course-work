package ua.opnu.labwork2.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Schema(description = "Запит на створення нового замовлення доставки")
public class DeliveryOrderCreateRequest {

    @NotNull(message = "Дата замовлення не може бути порожньою")
    @Schema(description = "Дата та час замовлення (не може бути в майбутньому часі за Правилом №5)", example = "2026-06-03T15:30:00")
    private LocalDateTime orderDate;

    @NotBlank(message = "Статус не може бути порожнім")
    @Schema(description = "Поточний статус виконання замовлення", example = "PENDING", allowableValues = {"PENDING", "DELIVERY", "COMPLETED", "CANCELLED"})
    private String status;

    @NotBlank(message = "Адреса доставки не може бути порожньою")
    @Schema(description = "Повна адреса, куди потрібно доставити замовлення", example = "м. Одеса, вул. Шевченка, буд. 1, кв. 12")
    private String deliveryAddress;

    // Геттери та сеттери
    public LocalDateTime getOrderDate() { return orderDate; }
    public void setOrderDate(LocalDateTime orderDate) { this.orderDate = orderDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getDeliveryAddress() { return deliveryAddress; }
    public void setDeliveryAddress(String deliveryAddress) { this.deliveryAddress = deliveryAddress; }
}
