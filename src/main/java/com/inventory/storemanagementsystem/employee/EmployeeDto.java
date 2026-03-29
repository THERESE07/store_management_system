package com.inventory.storemanagementsystem.employee;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class EmployeeDto {

    @NotBlank(message = "Employee name is required")
    private String name;

    // getters & setters
}
