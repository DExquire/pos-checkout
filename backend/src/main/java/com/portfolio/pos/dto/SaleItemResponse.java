package com.portfolio.pos.dto;

import java.math.BigDecimal;

public record SaleItemResponse(
        Long productId,
        String name,
        BigDecimal unitPrice,
        int quantity,
        BigDecimal lineTotal
) {}
