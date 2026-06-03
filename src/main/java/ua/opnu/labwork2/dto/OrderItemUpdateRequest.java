package ua.opnu.labwork2.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class OrderItemUpdateRequest {

    @NotNull(message = "quantity обов'язкове")
    @Min(value = 1, message = "значення повинно бути додатним числом")
    private Integer quantity;

    // Геттери та сеттери
    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
}
