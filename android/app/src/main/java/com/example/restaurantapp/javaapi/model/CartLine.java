package com.example.restaurantapp.javaapi.model;

import com.squareup.moshi.Json;

public final class CartLine {
    @Json(name = "menu_item_id") public int menuItemId;
    @Json(name = "quantity") public int quantity;

    public CartLine() {}
    public CartLine(int menuItemId, int quantity) {
        this.menuItemId = menuItemId;
        this.quantity = quantity;
    }
}
