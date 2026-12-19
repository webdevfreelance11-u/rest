package com.example.restaurantapp.javaapi.model;

import com.squareup.moshi.Json;

public final class Category {
    @Json(name = "id") public int id;
    @Json(name = "name") public String name;
    @Json(name = "image_url") public String imageUrl;
}
