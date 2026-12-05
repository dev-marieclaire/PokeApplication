package com.example.pokeapi.data.remote.dto

import androidx.annotation.StringRes
import com.example.pokeapi.R

data class LoginRequest(
    val email: String,
    val password: String,
    val device_name: String = "android"
)

data class RegisterRequest(
    val name: String,
    val email: String,
    val password: String,
    val password_confirmation: String,
    val region: String = "Kanto", // Tampoco debe ir aquí
    val device_name: String = "android"
)

// Usando la petición PATCH, Gson omite los campos sin datos (null), solo manda lo que tuvo cambios
data class UpdateTrainerRequest(
    val name: String? = null,
    val email: String? = null,
    val region: String? = null
)

data class StorePokemonRequest(
    val nombre: String,
    val tipo: String,
    val nivel: Int = 1
)

data class UpdatePokemonRequest(
    val nombre: String? = null,
    val tipo: String? = null,
    val nivel: Int? = null
)
