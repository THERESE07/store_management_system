package com.inventory.storemanagementsystem.employee;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.inventory.storemanagementsystem.sale.Sale;
import java.util.List;

import jakarta.persistence.*;

@Entity
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    // 🔥 RELATIONSHIP
    @OneToMany(mappedBy = "employee")
    @JsonIgnore
    private List<Sale> sales;

    public Employee() {}

    public Employee(String name) {
        this.name = name;
    }

    public Long getId() { return id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
