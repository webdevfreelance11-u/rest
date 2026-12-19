package com.example.restaurantapp.javaapi.net;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.security.crypto.EncryptedSharedPreferences;
import androidx.security.crypto.MasterKey;

/** Secure token storage. No tokens are ever placed in BuildConfig or source. */
public final class TokenStore {
    private final SharedPreferences prefs;

    public TokenStore(Context context) {
        try {
            MasterKey key = new MasterKey.Builder(context)
                    .setKeyScheme(MasterKey.KeyScheme.AES256_GCM).build();
            prefs = EncryptedSharedPreferences.create(context, "auth_secure", key,
                    EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
                    EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM);
        } catch (Exception e) {
            throw new IllegalStateException("Unable to create secure token storage", e);
        }
    }

    public void save(String access, String refresh, String audience) {
        prefs.edit().putString("access", access).putString("refresh", refresh)
                .putString("audience", audience).apply();
    }
    public String access() { return prefs.getString("access", null); }
    public String refresh() { return prefs.getString("refresh", null); }
    public String audience() { return prefs.getString("audience", "customer"); }
    public boolean isLoggedIn() { return access() != null; }
    public void clear() { prefs.edit().clear().apply(); }
}
