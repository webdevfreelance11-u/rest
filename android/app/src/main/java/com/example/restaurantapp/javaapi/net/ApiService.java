package com.example.restaurantapp.javaapi.net;

import com.example.restaurantapp.javaapi.model.ApiEnvelope;
import com.example.restaurantapp.javaapi.model.CartLine;
import com.example.restaurantapp.javaapi.model.Category;
import com.example.restaurantapp.javaapi.model.Dish;
import com.example.restaurantapp.javaapi.model.Order;
import com.example.restaurantapp.javaapi.model.QuoteRequest;
import com.example.restaurantapp.javaapi.model.Totals;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

import java.util.List;
import java.util.Map;

/** Retrofit declarations. Cart is local; the server only quotes totals. */
public interface ApiService {
    @GET("catalog/categories") Call<ApiEnvelope<List<Category>>> categories();
    @GET("catalog/menu") Call<ApiEnvelope<List<Dish>>> menu(
            @Query("q") String q, @Query("category") Integer category,
            @Query("veg") String veg, @Query("min_price") Double minPrice, @Query("max_price") Double maxPrice);
    @GET("catalog/featured") Call<ApiEnvelope<List<Dish>>> featured();
    @GET("home") Call<ApiEnvelope<Map<String, Object>>> home();
    @POST("cart/quote") Call<ApiEnvelope<Totals>> quote(@Body QuoteRequest request);
    @POST("orders") Call<ApiEnvelope<Order>> createOrder(@Body Map<String, Object> request);
    @GET("orders") Call<ApiEnvelope<List<Order>>> myOrders();
    @GET("orders/{id}") Call<ApiEnvelope<Order>> order(@retrofit2.http.Path("id") int id);
    @POST("auth/login") Call<ApiEnvelope<Map<String, Object>>> login(@Body Map<String, String> request);
    @POST("auth/register") Call<ApiEnvelope<Map<String, Object>>> register(@Body Map<String, String> request);
    @POST("auth/admin-login") Call<ApiEnvelope<Map<String, Object>>> adminLogin(@Body Map<String, String> request);
}
