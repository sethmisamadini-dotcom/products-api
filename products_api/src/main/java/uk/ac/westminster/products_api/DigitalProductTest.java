
package uk.ac.westminster.products_api;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DigitalProductTest {

    private final DigitalProduct ebook =
            new DigitalProduct(
                    1L, "E-book", 9.99, "/dl/1", 4.2
            );

    // Test 1: Update valid price
    @Test
    void shouldUpdatePriceWhenValid() {

        ebook.setPrice(7.49);

        assertEquals(7.49, ebook.getPrice(), 0.001);
    }

    // Test 2: Reject negative price
    @Test
    void shouldRejectNegativePrice() {

        assertThrows(
                IllegalArgumentException.class,
                () -> ebook.setPrice(-0.01)
        );
    }

    // Test 3: Apply 10% discount
    @Test
    void shouldApplyTenPercentDiscount() {

        ebook.applyDiscount(0.10);

        assertEquals(8.991,
                ebook.getDiscountedPrice(), 0.001);
    }

    // Test 4: Accept 0% discount
    @Test
    void shouldAcceptZeroDiscount() {

        ebook.applyDiscount(0);

        assertEquals(9.99,
                ebook.getDiscountedPrice(), 0.001);
    }

    // Test 5: Accept 20% discount
    @Test
    void shouldAcceptTwentyPercentDiscount() {

        ebook.applyDiscount(0.20);

        assertEquals(7.992,
                ebook.getDiscountedPrice(), 0.001);
    }

    // Test 6: Reject negative discount
    @Test
    void shouldRejectNegativeDiscount() {

        assertThrows(
                IllegalArgumentException.class,
                () -> ebook.applyDiscount(-0.01)
        );
    }

    // Test 7: Reject discount above 20%
    @Test
    void shouldRejectDiscountAboveTwentyPercent() {

        assertThrows(
                IllegalArgumentException.class,
                () -> ebook.applyDiscount(0.21)
        );
    }

    // Test 8: Price remains unchanged after rejected discount
    @Test
    void shouldKeepPriceAfterRejectedDiscount() {

        assertThrows(
                IllegalArgumentException.class,
                () -> ebook.applyDiscount(0.21)
        );

        assertEquals(9.99,
                ebook.getDiscountedPrice(), 0.001);
    }
}
