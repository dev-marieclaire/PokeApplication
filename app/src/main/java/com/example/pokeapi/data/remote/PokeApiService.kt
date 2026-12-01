package com.example.pokeapi.data.remote

import com.google.android.gms.cloudmessaging.RegisterRequest
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface PokeApiService
{
    @POST("register") suspend fun register(@Body body: RegisterRequest): AuthResponse
    @POST("login")    suspend fun login(@Body body: LoginRequest): AuthResponse
    @POST("logout")   suspend fun logout(): MessageResponse
}