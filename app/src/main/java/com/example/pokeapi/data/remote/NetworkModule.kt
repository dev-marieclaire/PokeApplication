package com.example.pokeapi.data.remote

import android.R.attr.level
import com.example.pokeapi.data.local.TokenManager
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit
import com.example.pokeapi.BuildConfig

// Apuntes:
// Retrofit es una librería que convierte interfaces de Kotlin (como la de PokeApiService)
// en llamadas HTTP reales, manejando la conversión de objetos JSON a objetos Kotlin (DTOs)
// automáticamente.
//
// Los interceptores de OkHttp (el motor de red que usa Retrofit) son como middlewares, pues
// se ejecutan en cada petición o respuesta, permitiendo añadir lógica global, como inyectar
// el token en la cabecera Authorization para Sanctum

// Pág. 17
object NetworkModule
{
    private val BASE_URL: String = BuildConfig.BASE_URL

    fun createApi(tokenManager: TokenManager): PokeApiService
    {
        val logging = HttpLoggingInterceptor().apply() // HttpLoggingInterceptor sirve para depurar, dejando registros en Logcat
        {
            level = when {
                BuildConfig.DEBUG -> HttpLoggingInterceptor.Level.BODY
                else -> HttpLoggingInterceptor.Level.NONE // Es peligroso dejar la opción de depuración activa en una Release,
            } // aunque es obvio que no va a haber release de esta aplicación.
        }

        val client = OkHttpClient.Builder() // Crea el cliente HTTP
            .addInterceptor(AuthInterceptor(tokenManager)) // Interceptor para el autenticado, se ejecuta en cada petición.
            .addInterceptor(logging) // Interceptor para los logs
            .connectTimeout(15, TimeUnit.SECONDS)
            .readTimeout(15, TimeUnit.SECONDS)
            .build()

        return Retrofit.Builder()
            .baseUrl(BASE_URL) // URL de la api
            .client(client) // Pasa el cliente OkHttp ya configurado con los interceptores.
            .addConverterFactory(GsonConverterFactory.create()) // Le indica a Retrofit que tiene qué convertir los datos a Gson
            .build()
            .create(PokeApiService::class.java)
    }
}