package com.example.car.car.dtos; // <--- corrigido

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CarRequest (
    @NotBlank(message = "Model is required")
    @Size(min = 3, max = 100, message = "Model must be between 3 and 100 characters")
    String model,

    @NotBlank(message = "Brand is required")
    @Size(min = 2, max = 50, message = "Brand must be between 2 and 50 characters")
    String brand,

    @Min(value = 1886, message = "Year must be greater than or equal to 1886")
    Integer publicationYear,

    @NotBlank(message = "Color is required")
    String color,

    @Min(value = 0, message = "Price must be greater than or equal to 0")
    double price,

    @NotBlank(message = "Fuel type is required")
    String fuelType
) {}