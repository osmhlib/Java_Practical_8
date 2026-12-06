package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class SubscriptionTest {

    private Subscription subscription;

    @BeforeEach
    void setUp() {
        subscription = new Subscription();
    }

    @Test
    void calculatesRegularPrice() {
        int months = 3;

        double result = subscription.price(months);

        assertEquals(597.0, result, 1e-9);
    }

    @Test
    void rejectsInvalidMonths() {
        int months = 0;

        assertThrows(IllegalArgumentException.class,
                () -> subscription.price(months));
    }

    @Test
    void calculatesDiscountedPrice() {
        int months = 8;

        double result = subscription.price(months);

        assertEquals(1432.8, result, 1e-9);
    }

    @ParameterizedTest
    @CsvSource({
            "1, 199.0",
            "5, 995.0",
            "6, 1074.6",
            "12, 2149.2"
    })
    void calculatesPriceOnBoundaries(int months, double expected) {

        double result = subscription.price(months);

        assertEquals(expected, result, 1e-9);
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 13})
    void rejectsOutOfRangeMonths(int months) {

        assertThrows(IllegalArgumentException.class,
                () -> subscription.price(months));
    }
}