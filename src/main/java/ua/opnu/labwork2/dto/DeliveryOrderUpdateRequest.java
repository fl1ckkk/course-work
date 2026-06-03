package ua.opnu.labwork2.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public class DeliveryOrderUpdateRequest {

    @NotNull(message = "orderDate обов'язкове")
    private LocalDateTime orderDate;

    @NotBlank(message = "status обов'язкове")
    private String status;

    @NotBlank(message = "deliveryAddress обов'язкове")
    @Size(min = 2, max = 150, message = "довжина від 2 до 150 символів")
    private String deliveryAddress;

    // Геттери та сеттери
    public LocalDateTime getOrderDate() { return orderDate; }
    public void setOrderDate(LocalDateTime orderDate) { this.orderDate = orderDate; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getDeliveryAddress() { return deliveryAddress; }
    public void setDeliveryAddress(String deliveryAddress) { this.deliveryAddress = deliveryAddress; }
}
