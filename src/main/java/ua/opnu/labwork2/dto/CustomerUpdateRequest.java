package ua.opnu.labwork2.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CustomerUpdateRequest {

    @NotBlank(message = "firstName обов'язкове")
    @Size(min = 2, max = 50, message = "довжина від 2 до 50 символів; не повинно складатися лише з пробілів")
    private String firstName;

    @NotBlank(message = "lastName обов'язкове")
    @Size(min = 2, max = 50, message = "довжина від 2 до 50 символів; не повинно складатися лише з пробілів")
    private String lastName;

    @NotBlank(message = "email обов'язкове")
    @Email(message = "має відповідати формату email")
    @Size(max = 100, message = "максимальна довжина 100 символів")
    private String email;

    @NotBlank(message = "phone обов'язкове")
    @Size(min = 10, max = 20, message = "довжина від 10 до 20 символів")
    private String phone;

    // Геттери та сеттери
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
}
