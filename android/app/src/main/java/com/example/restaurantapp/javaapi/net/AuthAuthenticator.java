package com.example.restaurantapp.javaapi.net;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.example.restaurantapp.BuildConfig;
import com.example.restaurantapp.javaapi.model.ApiEnvelope;
import com.squareup.moshi.Moshi;
import okhttp3.Authenticator;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.Route;

import java.io.IOException;

/** Refreshes expired access tokens once, then clears tokens on failure. */
public final class AuthAuthenticator implements Authenticator {
    private final TokenStore store;
    private final Moshi moshi;

    public AuthAuthenticator(TokenStore store, Moshi moshi) {
        this.store = store; this.moshi = moshi;
    }

    @Nullable @Override
    public Request authenticate(@Nullable Route route, @NonNull Response response) throws IOException {
        if (response.code() != 401) return null;
        String refresh = store.refresh();
        if (refresh == null) { store.clear(); return null; }
        String audience = store.audience();
        String path = "auth/refresh";
        RequestBody body = RequestBody.create(
                ("{\"refresh_token\":\"" + refresh + "\"}").getBytes(java.nio.charset.StandardCharsets.UTF_8),
                MediaType.parse("application/json"));
        okhttp3.OkHttpClient client = new okhttp3.OkHttpClient();
        Request req = new Request.Builder().url(BuildConfig.API_BASE_URL + path).post(body).build();
        try (Response refreshResponse = client.newCall(req).execute()) {
            if (!refreshResponse.isSuccessful()) { store.clear(); return null; }
            RefreshEnvelope env = moshi.adapter(RefreshEnvelope.class).fromJson(refreshResponse.body().string());
            if (env == null || env.data == null) { store.clear(); return null; }
            store.save(env.data.accessToken, env.data.refreshToken, audience);
            return response.request().newBuilder()
                    .header("Authorization", "Bearer " + env.data.accessToken).build();
        } catch (Exception e) {
            store.clear(); return null;
        }
    }

    public static final class TokenPair {
        @com.squareup.moshi.Json(name = "access_token") public String accessToken;
        @com.squareup.moshi.Json(name = "refresh_token") public String refreshToken;
    }
    private static final class RefreshEnvelope {
        @com.squareup.moshi.Json(name = "data") public TokenPair data;
    }
}
