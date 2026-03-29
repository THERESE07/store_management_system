package com.inventory.storemanagementsystem.sale;



import com.inventory.storemanagementsystem.product.Product;
import com.inventory.storemanagementsystem.employee.Employee;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class Sale {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 🔥 MANY SALES → ONE PRODUCT
    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;

    // 🔥 MANY SALES → ONE EMPLOYEE
    @ManyToOne
    @JoinColumn(name = "employee_id")
    private Employee employee;
    private int quantity;

    private LocalDateTime date = LocalDateTime.now();

    public Long getId() { return id; }

    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }

    public Employee getEmployee() { return employee; }
    public void setEmployee(Employee employee) { this.employee = employee; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public LocalDateTime getDate() { return date; }
}
