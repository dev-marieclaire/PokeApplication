package com.example.pokeapi.data.repository

import com.example.pokeapi.data.ApiResult
import com.example.pokeapi.data.local.TokenManager
import com.example.pokeapi.data.remote.PokeApiService
import com.example.pokeapi.data.remote.dto.LoginRequest
import com.example.pokeapi.data.remote.dto.RegisterRequest
import com.example.pokeapi.data.remote.dto.TrainerDto
import com.example.pokeapi.data.safeApiCall
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

// AuthRepository es el repositorio dedicado a el autenticado de usuarios.
// Recibe como parámetros la interfaz con las rutas y el gestor de tokens.
// Su propósito es gestionar las llamadas al servidor en las cuestiones
// específicas al autenticado.
class AuthRepository(private val api: PokeApiService, private val tokenManager: TokenManager)
{
    val isLoggedIn: Flow<Boolean> = tokenManager.token.map { it !=null }

    suspend fun login(email: String, password: String): ApiResult<TrainerDto>
    {
        val result = safeApiCall { api.login(LoginRequest(email, password)) }

        if (result is ApiResult.Success)
        {
            tokenManager.save(
                result.data.access_token,
                result.data.trainer.id
            )
        }

        return when (result) {
            is ApiResult.Success -> ApiResult.Success(result.data.trainer)
            is ApiResult.Error -> result
        }
    }

    suspend fun register(request: RegisterRequest): ApiResult<TrainerDto>
    {
        val result = safeApiCall { api.register(request) }

        if (result is ApiResult.Success)
        {
            tokenManager.save(
                result.data.access_token,
                result.data.trainer.id
            )
        }

        return when (result) {
            is ApiResult.Success -> ApiResult.Success(result.data.trainer)
            is ApiResult.Error -> result
        }
    }

    suspend fun logout()
    {
        safeApiCall { api.logout() }
        tokenManager.clear()
    }
}