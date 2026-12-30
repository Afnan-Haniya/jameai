package com.example.jameai;

import java.util.Locale;

public class PriceFormatter {

    public static String format(double price) {
        if (price == Math.rint(price)) {
            return String.format(Locale.US, "%.0f NIS", price);
        }
        return String.format(Locale.US, "%.1f NIS", price);
    }

    public static String formatRates(double daily, double semester) {
        return format(daily) + "/day · " + format(semester) + "/semester";
    }
}