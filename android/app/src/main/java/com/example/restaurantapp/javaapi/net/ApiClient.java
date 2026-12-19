package com.example.restaurantapp.javaapi.net;

import com.example.restaurantapp.BuildConfig;
import com.example.restaurantapp.javaapi.model.ApiEnvelope;
import com.squareup.moshi.Moshi;
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.moshi.MoshiConverterFactory;

import java.util.concurrent.TimeUnit;

/** Single Retrofit/OkHttp client shared by all repositories. */
public final class ApiClient {
    private final Retrofit retrofit;
    private final TokenStore tokenStore;

    public ApiClient(TokenStore tokenStore) {
        this.tokenStore = tokenStore;
        Moshi moshi = new Moshi.Builder().add(new KotlinJsonAdapterFactory()).build();
        OkHttpClient.Builder http = new OkHttpClient.Builder()
                .connectTimeout(20, TimeUnit.SECONDS).readTimeout(20, TimeUnit.SECONDS)
                .addInterceptor(new AuthInterceptor(tokenStore))
                .authenticator(new AuthAuthenticator(tokenStore, moshi));
        if (BuildConfig.DEBUG) {
            HttpLoggingInterceptor log = new HttpLoggingInterceptor();
            log.setLevel(HttpLoggingInterceptor.Level.BODY);
            http.addInterceptor(log);
        }
        retrofit = new Retrofit.Builder().baseUrl(BuildConfig.API_BASE_URL).client(http.build())
                .addConverterFactory(MoshiConverterFactory.create(moshi)).build();
    }

    public <T> T create(Class<T> service) { return retrofit.create(service); }
    public TokenStore tokenStore() { return tokenStore; }
    public Moshi moshi() { return new Moshi.Builder().add(new KotlinJsonAdapterFactory()).build(); }
    public static Class<?> envelopeType() { return ApiEnvelope.class; }
}
