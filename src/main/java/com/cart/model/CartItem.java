package com.cart.model;

import java.math.BigDecimal;

public class CartItem {

    private final String productName;
    private int quantity;
    private final BigDecimal unitPrice;

    public CartItem(String productName, int quantity, BigDecimal unitPrice) {
        this.productName = productName;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public void addQuantity(int qty) {
        this.quantity += qty;
    }

    public BigDecimal getTotalPrice() {
        return unitPrice.multiply(BigDecimal.valueOf(quantity));
    }

    public String getProductName() {
        return productName;
    }

    public int getQuantity() {
        return quantity;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }
}