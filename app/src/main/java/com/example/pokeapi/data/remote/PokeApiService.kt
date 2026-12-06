package com.example.pokeapi.data.remote

import com.example.pokeapi.data.remote.dto.AuthResponse
import com.example.pokeapi.data.remote.dto.DataResponse
import com.example.pokeapi.data.remote.dto.LoginRequest
import com.example.pokeapi.data.remote.dto.MessageResponse
import com.example.pokeapi.data.remote.dto.PageResponse
import com.example.pokeapi.data.remote.dto.PokemonDto
import com.example.pokeapi.data.remote.dto.RegisterRequest
import com.example.pokeapi.data.remote.dto.StorePokemonRequest
import com.example.pokeapi.data.remote.dto.TrainerDto
import com.example.pokeapi.data.remote.dto.UpdatePokemonRequest
import com.example.pokeapi.data.remote.dto.UpdateTrainerRequest
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query


// https://medium.com/@filjoseph/understanding-endpoints-in-programming-8c00a6299c72
// Un endpoint es una URL que un servicio o aplicación usa para comunicarse con otros
// sistemas, fuera o dentro del internet, pero dentro de una red interna.
// Es el tunel por el que envían peticiones y reciben respuestas.
// Dentro del contexto de una API, un endpoint es una dirección en la que se pueden
// destinar recursos.

// https://www.redhat.com/en/topics/api/what-is-a-rest-api
// https://www.ibm.com/es-es/think/topics/rest-apis
// Una API REST o API RESTful es una API que se ajusta a los principios de diseño del
// estilo arquitectónico REST, no es un protocolo o estándar. Los métodos GET, POST,
// PUT, DELETE, etc. existen por este diseño.
interface PokeApiService
{
    @POST("register")
    suspend fun register(@Body body: RegisterRequest): AuthResponse
    @POST("login")
    suspend fun login(@Body body: LoginRequest): AuthResponse
    @POST("logout")
    suspend fun logout(): MessageResponse

    // Endpoints para entrenadores
    @GET("trainers")
    suspend fun getTrainers(@Query("page") page: Int = 1): PageResponse<TrainerDto>

    @GET("trainers/{id}")
    suspend fun getTrainer(@Path("id") id: Int): DataResponse<TrainerDto>

    @PATCH("trainers/{id}")
    suspend fun updateTrainer(
        @Path("id") id: Int,
        @Body body: UpdateTrainerRequest
    ): DataResponse<TrainerDto>

    @DELETE("trainers/{id}")
    suspend fun deleteTrainer(
        @Path("id") id: Int
    ): MessageResponse

    // Endpoints para pokemones
    @GET("pokemons")
    suspend fun getMyPokemon(
        @Query("page") page: Int = 1
    ): PageResponse<PokemonDto>

    @POST("pokemons")
    suspend fun createPokemon(
        @Body body: StorePokemonRequest
    ): DataResponse<PokemonDto>

    @GET("pokemons/{id}")
    suspend fun getPokemon(
        @Path("id") id: Int
    ): DataResponse<PokemonDto>

    @PATCH("pokemons/{id}")
    suspend fun updatePokemon(
        @Path("id") id: Int,
        @Body body: UpdatePokemonRequest
    ): DataResponse<PokemonDto>

    @DELETE("pokemons/{id}")
    suspend fun deletePokemon(
        @Path("id") id: Int
    ): MessageResponse
}