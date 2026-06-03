package ua.opnu.labwork2.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

@Schema(description = "Запит на реєстрацію нового клієнта")
public class CustomerCreateRequest {

    @NotBlank(message = "Ім'я обов'язкове")
    private String firstName;

    @NotBlank(message = "Прізвище обов'язкове")
    private String lastName;

    @NotBlank(message = "Email обов'язковий")
    @Email(message = "Невірний формат email")
    private String email;

    @NotBlank(message = "Телефон обов'язковий")
    @Pattern(regexp = "^\\+380\\d{9}$", message = "Формат телефону має бути +380XXXXXXXXX")
    private String phone;

    // ПЕРЕНЕСИ АНОТАЦІЇ НА ГЕТТЕРИ:

    @Schema(description = "Ім'я клієнта", example = "Станіслав", requiredMode = Schema.RequiredMode.REQUIRED)
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    @Schema(description = "Прізвище клієнта", example = "Каменщик", requiredMode = Schema.RequiredMode.REQUIRED)
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    @Schema(description = "Електронна пошта для зв'язку", example = "stanislav@example.com", requiredMode = Schema.RequiredMode.REQUIRED)
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    @Schema(description = "Номер телефону в міжнародному форматі", example = "+380501234567", requiredMode = Schema.RequiredMode.REQUIRED)
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
}
