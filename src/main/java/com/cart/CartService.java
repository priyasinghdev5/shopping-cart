package com.cart;

import com.cart.model.CartItem;
import com.cart.model.CartSummary;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class CartService {

    private final PriceClient priceClient;
    private final Map<String, CartItem> cart = new HashMap<>();

    private static final BigDecimal TAX_RATE = new BigDecimal("0.125");

    public CartService(PriceClient priceClient) {
        this.priceClient = priceClient;
    }

    public void addProduct(String product, int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero");
        }

        if (cart.containsKey(product)) {
            cart.get(product).addQuantity(quantity);
        } else {
            BigDecimal price = safePrice(priceClient.getPrice(product));
            cart.put(product, new CartItem(product, quantity, price));
        }
    }

    public Map<String, CartItem> getCartItems() {
        return Collections.unmodifiableMap(cart);
    }

    public CartSummary calculateTotals() {

        BigDecimal subtotal = BigDecimal.ZERO;

        for (CartItem item : cart.values()) {
            subtotal = subtotal.add(item.getTotalPrice());
        }

        BigDecimal tax = subtotal.multiply(TAX_RATE);
        BigDecimal total = subtotal.add(tax);

        return new CartSummary(
                round(subtotal),
                round(tax),
                round(total)
        );
    }

    private BigDecimal round(BigDecimal value) {
        return value.setScale(2, RoundingMode.HALF_UP);
    }

    private BigDecimal safePrice(BigDecimal price) {
        return price != null ? price : BigDecimal.ZERO;
    }
}