package com.inventory.storemanagementsystem.employee;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository repo;

    public EmployeeService(EmployeeRepository repo) {
        this.repo = repo;
    }

    public Employee add(EmployeeDto dto) {
        Employee e = new Employee();
        e.setName(dto.getName());
        return repo.save(e);
    }

    public List<Employee> getAll() {
        return repo.findAll();
    }
}
