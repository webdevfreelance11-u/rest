package com.example.restaurantapp.javaapi.net;

import androidx.annotation.NonNull;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

import java.io.IOException;

/** Adds the customer/admin bearer token to all API requests except auth endpoints. */
public final class AuthInterceptor implements Interceptor {
    private final TokenStore store;

    public AuthInterceptor(TokenStore store) { this.store = store; }

    @NonNull @Override
    public Response intercept(@NonNull Chain chain) throws IOException {
        Request original = chain.request();
        String path = original.url().encodedPath();
        if (path.contains("/auth/")) return chain.proceed(original);
        String token = store.access();
        if (token == null) return chain.proceed(original);
        Request request = original.newBuilder()
                .header("Authorization", "Bearer " + token)
                .header("X-Auth-Audience", store.audience())
                .build();
        return chain.proceed(request);
    }
}
