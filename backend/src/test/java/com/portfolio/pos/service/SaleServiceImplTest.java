package com.portfolio.pos.service;

import com.portfolio.pos.dto.CheckoutRequest;
import com.portfolio.pos.dto.SaleResponse;
import com.portfolio.pos.exception.ResourceNotFoundException;
import com.portfolio.pos.model.Product;
import com.portfolio.pos.repo.ProductRepository;
import com.portfolio.pos.repo.SaleRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SaleServiceImplTest {

    @Mock
    SaleRepository sales;

    @Mock
    ProductRepository products;

    @InjectMocks
    SaleServiceImpl service;

    @Test
    void checkoutComputesTotalFromCatalogPrices() {
        when(products.findById(1L)).thenReturn(Optional.of(new Product("Espresso", "Drinks", new BigDecimal("2.40"))));
        when(products.findById(2L)).thenReturn(Optional.of(new Product("Muffin", "Bakery", new BigDecimal("2.10"))));
        when(sales.save(any())).thenAnswer(inv -> inv.getArgument(0));

        CheckoutRequest req = new CheckoutRequest("CARD", List.of(
                new CheckoutRequest.Line(1L, 2),  // 4.80
                new CheckoutRequest.Line(2L, 1)   // 2.10
        ));

        SaleResponse sale = service.checkout(req);

        assertEquals(new BigDecimal("6.90"), sale.total());
        assertEquals(2, sale.items().size());
        assertEquals("CARD", sale.paymentMethod());
    }

    @Test
    void checkoutWithUnknownProductFails() {
        when(products.findById(99L)).thenReturn(Optional.empty());
        CheckoutRequest req = new CheckoutRequest("CASH", List.of(new CheckoutRequest.Line(99L, 1)));
        assertThrows(ResourceNotFoundException.class, () -> service.checkout(req));
    }
}
