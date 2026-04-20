package com.cart;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class PriceClientTest {

    @Test
    void shouldFetchPrice() {
        PriceClient client = new PriceClient();
        BigDecimal price = client.getPrice("cornflakes");
        assertTrue(price.compareTo(new BigDecimal("0.00")) > 0);
    }
}
