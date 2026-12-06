package com.example.pokeapi.di

import android.app.Application
import android.content.Context
import com.example.pokeapi.data.local.TokenManager
import com.example.pokeapi.data.remote.NetworkModule
import com.example.pokeapi.data.repository.AuthRepository
import com.example.pokeapi.data.repository.PokemonRepository
import com.example.pokeapi.data.repository.TrainerRepository

// Página 19
class AppContainer(context: Context)
{
    val tokenManager = TokenManager(context)
    private val api = NetworkModule.createApi(tokenManager)

    val authRepository = AuthRepository(api, tokenManager) // respositorio del login
    val trainerRepository = TrainerRepository(api) // Repositorio del entrenador
    val pokemonRepository = PokemonRepository(api) // Repositorio de los pokemones
}

class PokeApiApp : Application()
{
    lateinit var container: AppContainer
    override fun onCreate()
    {
        super.onCreate() // Después de desencadenarse el onCreate de Application()
        container = AppContainer(this) // El contenedor se inicializa
    }
}
