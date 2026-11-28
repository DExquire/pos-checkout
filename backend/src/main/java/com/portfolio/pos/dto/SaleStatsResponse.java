package com.portfolio.pos.dto;

import java.math.BigDecimal;

public record SaleStatsResponse(
        long transactions,
        BigDecimal revenue,
        long itemsSold,
        BigDecimal avgTicket
) {}
