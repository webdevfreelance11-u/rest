package com.example.restaurantapp.javaapi.util;

import java.text.NumberFormat;
import java.util.Locale;

public final class CurrencyFormatter {
    private CurrencyFormatter() {}
    /** Rs. 1,234.50 — always two decimals, Pakistan locale. */
    @androidx.annotation.NonNull
    public static String format(double amount) {
        NumberFormat nf = NumberFormat.getInstance(new Locale("en", "PK"));
        nf.setMinimumFractionDigits(2);
        nf.setMaximumFractionDigits(2);
        return "Rs. " + nf.format(amount);
    }
}
