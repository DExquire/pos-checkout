package com.portfolio.pos.mapper;

import com.portfolio.pos.dto.ProductResponse;
import com.portfolio.pos.dto.SaleItemResponse;
import com.portfolio.pos.dto.SaleResponse;
import com.portfolio.pos.model.Product;
import com.portfolio.pos.model.Sale;
import com.portfolio.pos.model.SaleItem;

public final class PosMapper {

    private PosMapper() {}

    public static ProductResponse toResponse(Product p) {
        return new ProductResponse(p.getId(), p.getName(), p.getCategory(), p.getPrice());
    }

    public static SaleItemResponse toResponse(SaleItem i) {
        return new SaleItemResponse(i.getProductId(), i.getName(), i.getUnitPrice(), i.getQuantity(), i.getLineTotal());
    }

    public static SaleResponse toResponse(Sale s) {
        return new SaleResponse(
                s.getId(), s.getCreatedAt(), s.getTotal(), s.getPaymentMethod(),
                s.getItems().stream().map(PosMapper::toResponse).toList()
        );
    }
}
