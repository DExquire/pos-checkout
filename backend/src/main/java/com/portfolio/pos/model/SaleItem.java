package com.portfolio.pos.model;

import jakarta.persistence.Embeddable;
import java.math.BigDecimal;

@Embeddable
public class SaleItem {
    private Long productId;
    private String name;
    private BigDecimal unitPrice;
    private int quantity;
    private BigDecimal lineTotal;

    public SaleItem() {}
    public SaleItem(Long productId, String name, BigDecimal unitPrice, int quantity) {
        this.productId = productId; this.name = name; this.unitPrice = unitPrice;
        this.quantity = quantity; this.lineTotal = unitPrice.multiply(BigDecimal.valueOf(quantity));
    }
    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public BigDecimal getUnitPrice() { return unitPrice; }
    public void setUnitPrice(BigDecimal unitPrice) { this.unitPrice = unitPrice; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public BigDecimal getLineTotal() { return lineTotal; }
    public void setLineTotal(BigDecimal lineTotal) { this.lineTotal = lineTotal; }
}
