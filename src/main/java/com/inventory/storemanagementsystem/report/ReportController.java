package com.inventory.storemanagementsystem.report;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/reports")
public class ReportController {

    private final ReportService service;

    public ReportController(ReportService service) {
        this.service = service;
    }

    @GetMapping("/revenue")
    public double revenue() {
        return service.getTotalRevenue();
    }

    @GetMapping("/stock")
    public Object stock() {
        return service.getRemainingStock();
    }

    @GetMapping("/items-sold")
    public int itemsSold() {
        return service.getTotalItemsSold();
    }
}
