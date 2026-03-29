package com.inventory.storemanagementsystem.product;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repo;
    private final ProductMapper mapper;

    public ProductService(ProductRepository repo, ProductMapper mapper) {
        this.repo = repo;
        this.mapper = mapper;
    }

    public Product add(ProductDto dto) {
        return repo.save(mapper.toEntity(dto));
    }

    public List<Product> getAll() {
        return repo.findAll();
    }
}
