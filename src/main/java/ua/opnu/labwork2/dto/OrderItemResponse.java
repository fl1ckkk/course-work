package ua.opnu.labwork2.dto;

public class OrderItemResponse {
    private Long id;
    private Integer quantity;

    // Геттери та сеттери
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
}
