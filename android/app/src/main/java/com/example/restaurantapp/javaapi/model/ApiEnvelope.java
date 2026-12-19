package com.example.restaurantapp.javaapi.model;

import com.squareup.moshi.Json;

/** Standard API envelope: {"ok": true, "data": ...} or an error object. */
public final class ApiEnvelope<T> {
    @Json(name = "ok") public boolean ok;
    @Json(name = "data") public T data;
    @Json(name = "error") public ApiError error;

    public static final class ApiError {
        @Json(name = "code") public String code;
        @Json(name = "message") public String message;
    }
}
