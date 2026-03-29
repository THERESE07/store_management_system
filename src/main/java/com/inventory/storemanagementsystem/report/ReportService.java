package com.inventory.storemanagementsystem.report;

import com.inventory.storemanagementsystem.product.Product;
import com.inventory.storemanagementsystem.product.ProductRepository;
import com.inventory.storemanagementsystem.sale.Sale;
import com.inventory.storemanagementsystem.sale.SaleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReportService {

    private final SaleRepository saleRepo;
    private final ProductRepository productRepo;

    public ReportService(SaleRepository saleRepo, ProductRepository productRepo) {
        this.saleRepo = saleRepo;
        this.productRepo = productRepo;
    }

    // 💰 Total Revenue
    public double getTotalRevenue() {
        List<Sale> sales = saleRepo.findAll();
        return sales.stream()
                .mapToDouble(s -> s.getQuantity() * s.getProduct().getPrice())
                .sum();
    }

    // 📦 Remaining Stock
    public List<Product> getRemainingStock() {
        return productRepo.findAll();
    }

    // 📊 Total Items Sold
    public int getTotalItemsSold() {
        return saleRepo.findAll()
                .stream()
                .mapToInt(Sale::getQuantity)
                .sum();
    }
}
