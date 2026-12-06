package com.example.pokeapi.data.local

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore("session")

// Apuntes:
// ¿por qué de un token?
// Un token es una cadena de texto única que el servidor genera al iniciar sesión.
// La principal función es validar una identidad sin tener qué enviar usuario y
// contraseña.
//
// Esto es de gran utilidad porque ya no es necesario mandar una petición a la base
// de datos para validar los campos.
//
// Además, si se intercepta un token, este se puede destruir para preservar la
// seguridad del usuario sin afectar su sesión local.
//
// Con esto, los datos de inicio de sesión (como usuario, correo y contraseña) solo
// se tienen qué enviar una vez: en el Login.
//
// Laravel proporciona Sanctum, que es el sistema que gestiona estos tokens.
//
// ¿qué es Data Store y para qué sirve?
// Es una libería que, a grandes rasgos, sirve para guardar datos pequeños de forma
// segura y asíncrona en el almacenaiento local y es el sucesor del deprecado
// SharedPreferences.
//
// Un token tiene un plazo de expiración largo una vez generado, cuando la aplicación
// se cierra, el usuario no tiene qué verificarse de vuelta.
//
// Para tokens altamente sensibles, la recomendación es usar EncryptedSharedPreferences
//
// Página 16
class TokenManager(private val context: Context)
{
    private val _token = stringPreferencesKey("access_token")
    private val _trainer_id = intPreferencesKey("trainer_id")

    // token público, el cual es de solo lectura
    val token: Flow<String?> = context.dataStore.data.map { it[_token] }
    val trainerId: Flow<Int?> = context.dataStore.data.map { it[_trainer_id] }

    suspend fun save(new_token: String, new_trainerId: Int)
    {
        context.dataStore.edit {
            it[_token] = new_token
            it[_trainer_id] = new_trainerId
        }
    }

    suspend fun clear()
    { context.dataStore.edit { it.clear() } }
}
