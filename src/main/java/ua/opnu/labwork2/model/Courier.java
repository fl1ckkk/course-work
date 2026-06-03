package ua.opnu.labwork2.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "couriers")
public class Courier {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String firstName;
    private String lastName;
    private String phone;
    private String vehicleType;

    @JsonIgnore
    @ManyToMany(mappedBy = "couriers")
    private List<DeliveryOrder> orders;

    public Courier() {}

    public Courier(Long id, String firstName, String lastName, String phone, String vehicleType) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
        this.vehicleType = vehicleType;
    }

    public Long getId() { return id; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getPhone() { return phone; }
    public String getVehicleType() { return vehicleType; }
    public void setId(Long id) { this.id = id; }

    public List<DeliveryOrder> getOrders() { return orders; }
    public void setOrders(List<DeliveryOrder> orders) { this.orders = orders; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setVehicleType(String vehicleType) { this.vehicleType = vehicleType; }
}