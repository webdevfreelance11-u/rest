package com.example.restaurantapp.javaapi.model;

import com.squareup.moshi.Json;

public final class Order {
    @Json(name = "id") public int id;
    @Json(name = "order_number") public String orderNumber;
    @Json(name = "status") public String status;
    @Json(name = "order_type") public String orderType;
    @Json(name = "total_amount") public double totalAmount;
    @Json(name = "created_at") public String createdAt;
    @Json(name = "customer_name") public String customerName;
}
