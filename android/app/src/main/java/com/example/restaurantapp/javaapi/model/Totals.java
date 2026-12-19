package com.example.restaurantapp.javaapi.model;

import com.squareup.moshi.Json;

public final class Totals {
    @Json(name = "subtotal") public double subtotal;
    @Json(name = "discount") public double discount;
    @Json(name = "loyalty_discount") public double loyaltyDiscount;
    @Json(name = "tax") public double tax;
    @Json(name = "delivery_fee") public double deliveryFee;
    @Json(name = "total") public double total;
    @Json(name = "points_earned_estimate") public int pointsEarnedEstimate;
    @Json(name = "currency") public String currency;
}
