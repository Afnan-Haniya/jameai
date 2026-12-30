package com.example.jameai;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class PriceFormatterTest {

    @Test
    public void wholePriceHasNoDecimals() {
        assertEquals("5 NIS", PriceFormatter.format(5.0));
    }

    @Test
    public void halfPriceKeepsDecimal() {
        assertEquals("2.5 NIS", PriceFormatter.format(2.5));
    }

    @Test
    public void toolPriceShowsDayAndSemester() {
        assertEquals("5 NIS/day · 90 NIS/semester", PriceFormatter.formatRates(5, 90));
    }
}