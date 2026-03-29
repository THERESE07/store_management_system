package com.inventory.storemanagementsystem.employee;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @PostMapping
    public Employee add(@RequestBody @Valid EmployeeDto dto) {
        return service.add(dto);
    }

    @GetMapping
    public List<Employee> getAll() {
        return service.getAll();
    }
}
