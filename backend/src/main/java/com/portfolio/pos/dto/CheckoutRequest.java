package com.portfolio.pos.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.util.List;

public record CheckoutRequest(
        String paymentMethod,
        @NotEmpty @Valid List<Line> items
) {
    public record Line(
            @NotNull Long productId,
            @Positive int quantity
    ) {}
}
