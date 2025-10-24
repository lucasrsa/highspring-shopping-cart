package com.github.lucasrsa.utils;

import org.junit.jupiter.api.Test;

import java.text.NumberFormat;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

class UtilsTest {

    @Test
    void getPercentageValue() {
        // 10% of 200 = 20
        assertEquals(20.0, Utils.getPercentageValue(200.0, 10.0), 0.0001);

        // 0% of 150 = 0
        assertEquals(0.0, Utils.getPercentageValue(150.0, 0.0), 0.0001);

        // 100% of 99.99 = 99.99
        assertEquals(99.99, Utils.getPercentageValue(99.99, 100.0), 0.0001);

        // Negative percentage (should be negative)
        assertEquals(-50.0, Utils.getPercentageValue(500.0, -10.0), 0.0001);
    }

    @Test
    void testGetValueString() {
        double value = 1234.56;
        String formatted = Utils.getValueString(value);

        String expected = NumberFormat.getCurrencyInstance(Locale.CANADA_FRENCH).format(value);

        assertEquals(expected, formatted);
    }

    @Test
    void testGetValueStringZeroValue() {
        String formatted = Utils.getValueString(0);
        assertEquals(NumberFormat.getCurrencyInstance(Locale.CANADA_FRENCH).format(0), formatted);
    }
}