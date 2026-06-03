package ua.opnu.labwork2.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Інформація про профіль клієнта")
public class CustomerResponse {

    @Schema(description = "Глобальний ID клієнта в системі", example = "1")
    private Long id;

    @Schema(description = "Ім'я клієнта", example = "Станіслав")
    private String firstName;

    @Schema(description = "Прізвище клієнта", example = "Каменьщик")
    private String lastName;

    @Schema(description = "Електронна адреса", example = "stanislav@example.com")
    private String email;

    @Schema(description = "Контактний номер телефону", example = "+380501234567")
    private String phone;

    // Геттери та сеттери
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
}
