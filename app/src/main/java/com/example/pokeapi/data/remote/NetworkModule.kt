package com.example.pokeapi.data.remote

import android.R.attr.level
import com.example.pokeapi.data.local.TokenManager
import okhttp3.logging.HttpLoggingInterceptor

object NetworkModule
{
    private val BASE_URL: String = BuildConfig.BASE_URL

    fun createApi(tokenManager: TokenManager): PokeApiService
    {
        val logging = HttpLoggingInterceptor().apply
        { level = if () }
    }
}