package ua.opnu.labwork2.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "delivery_orders")
public class DeliveryOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime orderDate;

    private String status;

    private String deliveryAddress;

    // Зв'язок 1:N з Клієнтом
    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    // Зв'язок M:N з Кур'єрами
    @ManyToMany
    @JoinTable(
            name = "order_couriers",
            joinColumns = @JoinColumn(name = "order_id"),
            inverseJoinColumns = @JoinColumn(name = "courier_id")
    )
    private List<Courier> couriers;

    // Зв'язок 1:N з Позиціями замовлення
    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL)
    private List<OrderItem> items;

    // 1. Порожній конструктор (обов'язковий для JPA)
    public DeliveryOrder() {}

    // 2. Конструктор, який використовується у ваших контролерах (щоб прибрати помилку)
    public DeliveryOrder(Long id, LocalDateTime orderDate, String status, String deliveryAddress) {
        this.id = id;
        this.orderDate = orderDate;
        this.status = status;
        this.deliveryAddress = deliveryAddress;
    }

    // Геттери та сеттери
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDateTime getOrderDate() { return orderDate; }
    public void setOrderDate(LocalDateTime orderDate) { this.orderDate = orderDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getDeliveryAddress() { return deliveryAddress; }
    public void setDeliveryAddress(String deliveryAddress) { this.deliveryAddress = deliveryAddress; }

    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }

    public List<Courier> getCouriers() { return couriers; }
    public void setCouriers(List<Courier> couriers) { this.couriers = couriers; }

    public List<OrderItem> getItems() { return items; }
    public void setItems(List<OrderItem> items) { this.items = items; }
}