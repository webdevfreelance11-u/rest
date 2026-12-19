package com.example.restaurantapp.javaapi.util;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public final class DateFormatter {
    private DateFormatter() {}
    private static final ZoneId PKT = ZoneId.of("Asia/Karachi");

    public static String formatIso(String iso) {
        if (iso == null) return "";
        try {
            return DateTimeFormatter.ofPattern("dd MMM, h:mm a")
                    .withZone(PKT).format(Instant.parse(iso));
        } catch (Exception e) { return iso; }
    }
}
