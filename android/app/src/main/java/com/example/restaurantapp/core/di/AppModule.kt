package com.example.restaurantapp.core.di

import android.content.Context
import com.example.restaurantapp.javaapi.net.ApiClient
import com.example.restaurantapp.javaapi.net.TokenStore
import com.example.restaurantapp.javaapi.repo.CatalogRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides @Singleton fun tokenStore(@ApplicationContext c: Context) = TokenStore(c)
    @Provides @Singleton fun apiClient(ts: TokenStore) = ApiClient(ts)
    @Provides @Singleton fun catalogRepository(client: ApiClient) = CatalogRepository(client)
}
