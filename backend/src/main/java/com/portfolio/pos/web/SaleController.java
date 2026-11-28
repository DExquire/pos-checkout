package com.portfolio.pos.web;

import com.portfolio.pos.dto.CheckoutRequest;
import com.portfolio.pos.dto.SaleResponse;
import com.portfolio.pos.dto.SaleStatsResponse;
import com.portfolio.pos.service.SaleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sales")
@Tag(name = "Sales", description = "Checkout and sales history")
public class SaleController {

    private final SaleService service;

    public SaleController(SaleService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "List sales (most recent first)")
    public List<SaleResponse> all() {
        return service.list();
    }

    @GetMapping("/stats")
    @Operation(summary = "Aggregate sales statistics")
    public SaleStatsResponse stats() {
        return service.stats();
    }

    @PostMapping("/checkout")
    @Operation(summary = "Create a sale from a cart")
    public SaleResponse checkout(@Valid @RequestBody CheckoutRequest request) {
        return service.checkout(request);
    }
}
