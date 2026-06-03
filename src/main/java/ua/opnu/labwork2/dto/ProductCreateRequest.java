package ua.opnu.labwork2.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class ProductCreateRequest {

    @NotBlank(message = "name обов'язкове")
    @Size(min = 2, max = 150, message = "довжина від 2 до 150 символів; не повинно складатися лише з пробілів")
    private String name;

    @NotBlank(message = "description обов'язкове")
    @Size(min = 10, max = 2000, message = "довжина від 10 до 2000 символів")
    private String description;

    @NotNull(message = "weight обов'язкове")
    @Min(value = 0, message = "значення повинно бути більшим або рівним 0")
    private Double weight;

    // Геттери та сеттери
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description ) { this.description = description; }
    public Double getWeight() { return weight; }
    public void setWeight(Double weight) { this.weight = weight; }
}
