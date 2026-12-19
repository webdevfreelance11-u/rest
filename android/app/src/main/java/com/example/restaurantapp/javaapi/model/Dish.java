package com.example.restaurantapp.javaapi.model;

import com.squareup.moshi.Json;

/** Menu item DTO. Prices are display-only; the server is authoritative. */
public final class Dish {
    @Json(name = "id") public int id;
    @Json(name = "name") public String name;
    @Json(name = "description") public String description;
    @Json(name = "price") public double price;
    @Json(name = "image_url") public String imageUrl;
    @Json(name = "is_veg") public boolean isVeg;
    @Json(name = "is_available") public boolean isAvailable;
    @Json(name = "category_name") public String categoryName;
    @Json(name = "tags") public String[] tags;
}
