package com.example.restaurantapp.javaapi.util;

import java.util.regex.Pattern;

public final class Validators {
    private Validators() {}
    private static final Pattern PHONE = Pattern.compile("^[0-9+\\-\\s]{7,20}$");
    private static final Pattern EMAIL = Pattern.compile("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");

    public static boolean phone(String v) { return v != null && PHONE.matcher(v.trim()).matches(); }
    public static boolean email(String v) { return v == null || v.trim().isEmpty() || EMAIL.matcher(v.trim()).matches(); }
    public static boolean required(String v) { return v != null && !v.trim().isEmpty(); }
}
