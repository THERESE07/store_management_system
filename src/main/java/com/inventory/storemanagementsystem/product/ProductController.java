package com.inventory.storemanagementsystem.product;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @PostMapping
    public Product add(@RequestBody @Valid ProductDto dto) {
        return service.add(dto);
    }

    @GetMapping
    public List<Product> getAll() {
        return service.getAll();
    }
}
