package com.portfolio.pos.service;

import com.portfolio.pos.dto.CheckoutRequest;
import com.portfolio.pos.dto.SaleResponse;
import com.portfolio.pos.dto.SaleStatsResponse;

import java.util.List;

public interface SaleService {
    List<SaleResponse> list();
    SaleStatsResponse stats();
    SaleResponse checkout(CheckoutRequest request);
}
