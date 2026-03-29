package com.inventory.storemanagementsystem.sale;

import com.inventory.storemanagementsystem.product.*;
import com.inventory.storemanagementsystem.employee.*;
import org.springframework.stereotype.Service;
import com.inventory.storemanagementsystem.exception.*;


@Service
public class SaleService {

    private final SaleRepository saleRepo;
    private final ProductRepository productRepo;
    private final EmployeeRepository employeeRepo;

    public SaleService(SaleRepository saleRepo,
                       ProductRepository productRepo,
                       EmployeeRepository employeeRepo) {
        this.saleRepo = saleRepo;
        this.productRepo = productRepo;
        this.employeeRepo = employeeRepo;
    }

    public Sale makeSale(Long productId, Long employeeId, int quantity) {

        Product product = productRepo.findById(productId)
                .orElseThrow(() -> new ProductNotFoundException("Product not found"));

        Employee employee = employeeRepo.findById(employeeId)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found"));

        if (product.getQuantity() < quantity) {
            throw new RuntimeException("Not enough stock!");
        }

        product.setQuantity(product.getQuantity() - quantity);
        productRepo.save(product);

        Sale sale = new Sale();
        sale.setProduct(product);
        sale.setEmployee(employee);
        sale.setQuantity(quantity);

        return saleRepo.save(sale);
    }
}
