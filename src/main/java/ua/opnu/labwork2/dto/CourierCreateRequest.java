package ua.opnu.labwork2.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class CourierCreateRequest {

    @NotBlank(message = "firstName обов'язкове")
    @Size(min = 2, max = 50, message = "довжина від 2 до 50 символів; не повинно складатися лише з пробілів")
    private String firstName;

    @NotBlank(message = "lastName обов'язкове")
    @Size(min = 2, max = 50, message = "довжина від 2 до 50 символів; не повинно складатися лише з пробілів")
    private String lastName;

    @NotBlank(message = "phone обов'язкове")
    @Size(min = 10, max = 20, message = "довжина від 10 до 20 символів")
    @Pattern(regexp = "^[0-9\\s+\\-]+$", message = "допускаються цифри, пробіли та символ +")
    private String phone;

    @NotBlank(message = "vehicleType обов'язкове")
    @Size(min = 2, max = 150, message = "довжина від 2 до 150 символів; не повинно складатися лише з пробілів")
    private String vehicleType;

    // Геттери та сеттери
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getVehicleType() { return vehicleType; }
    public void setVehicleType(String vehicleType) { this.vehicleType = vehicleType; }
}
