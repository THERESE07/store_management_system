package com.inventory.storemanagementsystem.sale;


import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/sales")
public class SaleController {

    private final SaleService service;

    public SaleController(SaleService service) {
        this.service = service;
    }

    @PostMapping
    public Sale sell(@RequestBody @Valid SalesRequestDto dto) {
        return service.makeSale(
                dto.getProductId(),
                dto.getEmployeeId(),
                dto.getQuantity()
        );
    }
}
