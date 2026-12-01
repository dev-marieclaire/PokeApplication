package com.example.pokeapi.data.remote.dto

data class LoginRequest(
    val email: String,
    val password: String,
    val device_name: String = "android" // no debe ir aquí
)

data class RegisterRequest(
    val name: String,
    val email: String,
    val password: String,
    val password_confirmation: String,
    val region: String = "Kanto", // Tampoco debe ir aquí
    val device_name: String = "android" // Ni aquí
)

// Usando la petición PATCH, Gson omite los campos sin datos (null), solo manda lo que tuvo cambios
