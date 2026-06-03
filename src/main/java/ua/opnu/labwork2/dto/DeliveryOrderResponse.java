package ua.opnu.labwork2.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDateTime;

@Schema(description = "Об'єкт відповіді з даними про замовлення доставки")
public class DeliveryOrderResponse {

    @Schema(description = "Унікальний ідентифікатор замовлення в базі даних", example = "102")
    private Long id;

    @Schema(description = "Дата та час реєстрації замовлення", example = "2026-06-03T15:30:00")
    private LocalDateTime orderDate;

    @Schema(description = "Поточний статус замовлення", example = "PENDING")
    private String status;

    @Schema(description = "Адреса доставки замовлення", example = "м. Одеса, вул. Шевченка, буд. 1, кв. 12")
    private String deliveryAddress;

    // Геттери та сеттери
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDateTime getOrderDate() { return orderDate; }
    public void setOrderDate(LocalDateTime orderDate) { this.orderDate = orderDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getDeliveryAddress() { return deliveryAddress; }
    public void setDeliveryAddress(String deliveryAddress) { this.deliveryAddress = deliveryAddress; }
}
