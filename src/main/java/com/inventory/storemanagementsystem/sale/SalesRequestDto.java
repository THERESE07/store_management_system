package com.inventory.storemanagementsystem.sale;


import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class SalesRequestDto {

    @NotNull(message = "Product ID is required")
    private Long productId;

    @NotNull(message = "Employee ID is required")
    private Long employeeId;

    @Min(value = 1, message = "Quantity must be at least 1")
    private int quantity;

    // getters & setters
}
