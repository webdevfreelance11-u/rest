package com.example.restaurantapp.javaapi.model;

import com.squareup.moshi.Json;

import java.util.List;

public final class QuoteRequest {
    @Json(name = "items") public List<CartLine> items;
    @Json(name = "promo_code") public String promoCode;
    @Json(name = "order_type") public String orderType;
    @Json(name = "points_to_redeem") public int pointsToRedeem;
}
