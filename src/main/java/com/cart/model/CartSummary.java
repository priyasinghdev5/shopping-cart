package com.cart.model;

import java.math.BigDecimal;

public class CartSummary {

    private final BigDecimal subtotal;
    private final BigDecimal tax;
    private final BigDecimal total;

    public CartSummary(BigDecimal subtotal, BigDecimal tax, BigDecimal total) {
        this.subtotal = subtotal;
        this.tax = tax;
        this.total = total;
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public BigDecimal getTax() {
        return tax;
    }

    public BigDecimal getTotal() {
        return total;
    }
}