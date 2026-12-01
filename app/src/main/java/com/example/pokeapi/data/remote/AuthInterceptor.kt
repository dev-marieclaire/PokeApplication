package com.example.pokeapi.data.remote

import com.example.pokeapi.data.local.TokenManager
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import okhttp3.Response

// Apuntes:
// Cuando un usuario hace POST en la ruta correspondiente al login, Sanctum genera
// un token, lo guarda hasheado en la BD y lo devuelve en texto plano al cliente,
// que en este caso es esta aplicación. Esto solo ocurre una vez.
// A partir de esto, Sanctum espera recibir ese token en la cabecera
// Authorization: Bearer <token>
class AuthInterceptor(private val tokenManager: TokenManager): Interceptor
{
    override fun intercept(chain: Interceptor.Chain): Response {
        val token = runBlocking { tokenManager.token.first() }
        val request = chain.request().newBuilder()
            .header("Accept", "application/json") // Información dentro del header del paquete con la petición
            .apply { if (token != null) header("Authorization", "Bearer " + token) }
            .build()

        return chain.proceed(request)
    }
}