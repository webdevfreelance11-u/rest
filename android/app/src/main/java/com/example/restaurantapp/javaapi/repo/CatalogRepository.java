package com.example.restaurantapp.javaapi.repo;

import com.example.restaurantapp.javaapi.model.ApiEnvelope;
import com.example.restaurantapp.javaapi.model.CartLine;
import com.example.restaurantapp.javaapi.model.Category;
import com.example.restaurantapp.javaapi.model.Dish;
import com.example.restaurantapp.javaapi.model.Order;
import com.example.restaurantapp.javaapi.model.QuoteRequest;
import com.example.restaurantapp.javaapi.model.Totals;
import com.example.restaurantapp.javaapi.net.ApiClient;
import com.example.restaurantapp.javaapi.net.ApiService;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/** Java repository called from Kotlin ViewModels via Hilt. */
public final class CatalogRepository {
    private final ApiService api;

    public CatalogRepository(ApiClient client) { this.api = client.create(ApiService.class); }

    public List<Dish> menu(String q, Integer category, String veg, Double min, Double max) throws IOException {
        return unwrap(api.menu(q, category, veg, min, max).execute()).data;
    }
    public List<Category> categories() throws IOException { return unwrap(api.categories().execute()).data; }
    public List<Dish> featured() throws IOException { return unwrap(api.featured().execute()).data; }
    public Totals quote(List<CartLine> lines, String promo, String orderType, int points) throws IOException {
        QuoteRequest req = new QuoteRequest();
        req.items = lines; req.promoCode = promo; req.orderType = orderType; req.pointsToRedeem = points;
        return unwrap(api.quote(req).execute()).data;
    }
    public Order createOrder(Map<String, Object> payload) throws IOException { return unwrap(api.createOrder(payload).execute()).data; }
    public List<Order> myOrders() throws IOException { return unwrap(api.myOrders().execute()).data; }
    public Map<String, Object> login(String email, String password) throws IOException {
        return unwrap(api.login(Map.of("email", email, "password", password)).execute()).data;
    }
    public Map<String, Object> adminLogin(String email, String password) throws IOException {
        return unwrap(api.adminLogin(Map.of("email", email, "password", password)).execute()).data;
    }

    private static <T> ApiEnvelope<T> unwrap(retrofit2.Response<ApiEnvelope<T>> r) throws IOException {
        if (!r.isSuccessful() || r.body() == null || !r.body().ok) {
            String msg = r.body() != null && r.body().error != null ? r.body().error.message : "Request failed (" + r.code() + ")";
            throw new IOException(msg);
        }
        return r.body();
    }
}
