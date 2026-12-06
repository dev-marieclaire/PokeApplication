package com.example.pokeapi.data.repository

import com.example.pokeapi.data.ApiResult
import com.example.pokeapi.data.remote.PokeApiService
import com.example.pokeapi.data.remote.dto.MessageResponse
import com.example.pokeapi.data.remote.dto.PageResponse
import com.example.pokeapi.data.remote.dto.PokemonDto
import com.example.pokeapi.data.remote.dto.StorePokemonRequest
import com.example.pokeapi.data.remote.dto.UpdatePokemonRequest
import com.example.pokeapi.data.safeApiCall

class PokemonRepository(private val api: PokeApiService)
{
    // Todas las funciones deben ser asincronas.
    suspend fun getMyPokemon(page: Int = 1): ApiResult<PageResponse<PokemonDto>> =
        safeApiCall { api.getMyPokemon(page) }

    suspend fun createPokemon(request: StorePokemonRequest): ApiResult<PokemonDto>
    {
        val result = safeApiCall { api.createPokemon(request) }

        return when (result)
        {
            is ApiResult.Success -> ApiResult.Success(result.data.data)
            is ApiResult.Error -> result
        }
    }

    suspend fun getPokemon(id: Int): ApiResult<PokemonDto> = safeApiCall { api.getPokemon(id).data }

    suspend fun updatePokemon(id: Int, request: UpdatePokemonRequest): ApiResult<PokemonDto>
    {
        val result = safeApiCall { api.updatePokemon(id, request) }

        return when (result)
        {
            is ApiResult.Success -> ApiResult.Success(result.data.data)
            is ApiResult.Error -> result // ApiResult le da formato a los errores.
        }
    }

    suspend fun deletePokemon(id: Int): ApiResult<MessageResponse> =
        safeApiCall { api.deletePokemon(id) }
}
