package com.portfolio.pos.service;

import com.portfolio.pos.dto.CheckoutRequest;
import com.portfolio.pos.dto.SaleResponse;
import com.portfolio.pos.dto.SaleStatsResponse;
import com.portfolio.pos.exception.ResourceNotFoundException;
import com.portfolio.pos.mapper.PosMapper;
import com.portfolio.pos.model.Product;
import com.portfolio.pos.model.Sale;
import com.portfolio.pos.model.SaleItem;
import com.portfolio.pos.repo.ProductRepository;
import com.portfolio.pos.repo.SaleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
@Transactional
public class SaleServiceImpl implements SaleService {

    private final SaleRepository sales;
    private final ProductRepository products;

    public SaleServiceImpl(SaleRepository sales, ProductRepository products) {
        this.sales = sales;
        this.products = products;
    }

    @Override
    @Transactional(readOnly = true)
    public List<SaleResponse> list() {
        return sales.findAllByOrderByCreatedAtDesc().stream().map(PosMapper::toResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public SaleStatsResponse stats() {
        List<Sale> all = sales.findAll();
        BigDecimal revenue = all.stream().map(Sale::getTotal).reduce(BigDecimal.ZERO, BigDecimal::add);
        long itemsSold = all.stream().flatMap(s -> s.getItems().stream()).mapToLong(SaleItem::getQuantity).sum();
        BigDecimal avg = all.isEmpty()
                ? BigDecimal.ZERO
                : revenue.divide(BigDecimal.valueOf(all.size()), 2, RoundingMode.HALF_UP);
        return new SaleStatsResponse(all.size(), revenue, itemsSold, avg);
    }

    @Override
    public SaleResponse checkout(CheckoutRequest request) {
        Sale sale = new Sale();
        sale.setPaymentMethod(request.paymentMethod() == null ? "CASH" : request.paymentMethod());

        BigDecimal total = BigDecimal.ZERO;
        for (CheckoutRequest.Line line : request.items()) {
            Product p = products.findById(line.productId())
                    .orElseThrow(() -> new ResourceNotFoundException("Product " + line.productId() + " not found"));
            SaleItem item = new SaleItem(p.getId(), p.getName(), p.getPrice(), line.quantity());
            sale.getItems().add(item);
            total = total.add(item.getLineTotal());
        }

        sale.setTotal(total);
        return PosMapper.toResponse(sales.save(sale));
    }
}
