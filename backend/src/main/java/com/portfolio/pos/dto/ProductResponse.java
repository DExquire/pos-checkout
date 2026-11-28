package com.portfolio.pos.dto;

import java.math.BigDecimal;

public record ProductResponse(Long id, String name, String category, BigDecimal price) {}
