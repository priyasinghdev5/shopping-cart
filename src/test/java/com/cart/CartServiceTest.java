package com.cart;

import com.cart.model.CartSummary;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CartServiceTest {

    @Mock
    private PriceClient priceClient;

    @InjectMocks
    private CartService cart;

    private static final BigDecimal CORNFLAKES_PRICE = new BigDecimal("2.52");
    private static final BigDecimal WEETABIX_PRICE = new BigDecimal("9.98");

    @Test
    void shouldCalculateCorrectTotals() {
        when(priceClient.getPrice("cornflakes")).thenReturn(CORNFLAKES_PRICE);
        when(priceClient.getPrice("weetabix")).thenReturn(WEETABIX_PRICE);

        cart.addProduct("cornflakes", 1);
        cart.addProduct("cornflakes", 1);
        cart.addProduct("weetabix", 1);

        CartSummary summary = cart.calculateTotals();

        assertEquals(new BigDecimal("15.02"), summary.getSubtotal());
        assertEquals(new BigDecimal("1.88"), summary.getTax());
        assertEquals(new BigDecimal("16.90"), summary.getTotal());
    }

    @Test
    void shouldThrowExceptionForInvalidQuantity() {
        assertThrows(IllegalArgumentException.class, () ->
                cart.addProduct("cornflakes", 0)
        );
    }

    @Test
    void shouldHandleEmptyCart() {
        CartSummary summary = cart.calculateTotals();

        assertEquals(new BigDecimal("0.00"), summary.getSubtotal());
        assertEquals(new BigDecimal("0.00"), summary.getTax());
        assertEquals(new BigDecimal("0.00"), summary.getTotal());
    }

    @Test
    void shouldAddNewProductToCart() {
        when(priceClient.getPrice("cornflakes")).thenReturn(CORNFLAKES_PRICE);

        cart.addProduct("cornflakes", 1);

        assertEquals(1, cart.getCartItems().get("cornflakes").getQuantity());
        assertEquals(CORNFLAKES_PRICE,
                cart.getCartItems().get("cornflakes").getUnitPrice());
    }

    @Test
    void shouldIncreaseQuantityWhenAddingSameProduct() {
        when(priceClient.getPrice("cornflakes")).thenReturn(CORNFLAKES_PRICE);

        cart.addProduct("cornflakes", 1);
        cart.addProduct("cornflakes", 2);

        assertEquals(3, cart.getCartItems().get("cornflakes").getQuantity());
    }

    @Test
    void shouldHandleMultipleDifferentProducts() {
        when(priceClient.getPrice("cornflakes")).thenReturn(CORNFLAKES_PRICE);
        when(priceClient.getPrice("weetabix")).thenReturn(WEETABIX_PRICE);

        cart.addProduct("cornflakes", 1);
        cart.addProduct("weetabix", 1);

        assertEquals(2, cart.getCartItems().size());
    }

    @Test
    void shouldCalculateTaxCorrectly() {
        when(priceClient.getPrice("cornflakes")).thenReturn(CORNFLAKES_PRICE);

        cart.addProduct("cornflakes", 2);

        CartSummary summary = cart.calculateTotals();

        assertEquals(new BigDecimal("0.63"), summary.getTax());
    }

    @Test
    void shouldRoundValuesCorrectly() {
        when(priceClient.getPrice("test")).thenReturn(new BigDecimal("1.111"));

        cart.addProduct("test", 1);
        CartSummary summary = cart.calculateTotals();

        assertEquals(new BigDecimal("1.11"), summary.getSubtotal());
    }

    @Test
    void shouldHandleUnknownProduct() {
        when(priceClient.getPrice("unknown")).thenReturn(BigDecimal.ZERO);

        cart.addProduct("unknown", 1);

        assertEquals(BigDecimal.ZERO,
                cart.getCartItems().get("unknown").getUnitPrice());
    }

    @Test
    void shouldHandleLargeQuantities() {
        when(priceClient.getPrice("cornflakes")).thenReturn(CORNFLAKES_PRICE);

        cart.addProduct("cornflakes", 1000);

        assertEquals(1000,
                cart.getCartItems().get("cornflakes").getQuantity());

        CartSummary summary = cart.calculateTotals();

        assertEquals(new BigDecimal("2520.00"), summary.getSubtotal());
        assertEquals(new BigDecimal("315.00"), summary.getTax());
        assertEquals(new BigDecimal("2835.00"), summary.getTotal());
    }

    @Test
    void shouldCallPriceClientOnlyOncePerProduct() {
        when(priceClient.getPrice("cornflakes")).thenReturn(CORNFLAKES_PRICE);

        cart.addProduct("cornflakes", 1);
        cart.addProduct("cornflakes", 2);

        verify(priceClient, times(1)).getPrice("cornflakes");
    }
}