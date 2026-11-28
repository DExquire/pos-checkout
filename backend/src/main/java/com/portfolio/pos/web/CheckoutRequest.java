package com.portfolio.pos.web;

import java.util.List;

public class CheckoutRequest {
    public String paymentMethod;
    public List<Line> items;

    public static class Line {
        public Long productId;
        public int quantity;
    }
}
