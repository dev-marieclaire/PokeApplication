package com.example.pokeapi.ui.screens.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.room.util.copy
import com.example.pokeapi.data.repository.AuthRepository
import com.example.pokeapi.data.safeApiCall
import com.example.pokeapi.ui.UiState
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class SplashUiState(
    val loading: Boolean,
    val isLoggedIn: Boolean? = null
)

class SplashViewModel(private val repository: AuthRepository) : ViewModel()
{
    // Llamada al constructor con el estado inicial de carga, de tipo flow
    private val _uiState = MutableStateFlow<SplashUiState>(SplashUiState(false, false))
    val uiState: StateFlow<SplashUiState> = _uiState.asStateFlow()

    init {
        // Launch = haz esto en segundo plano.
        // La razón de por qué se inicia la corrutina desde el viewModel es por el ciclo de
        // vida, nosotros deseamos tener la corrutina activa solo cuando el ViewModel está
        // vivo y evitar un sobreuso de memoria. Caso demasiado opuesto sería un GlobalScope.launch()
        viewModelScope.launch { checkSession() }
    }

    fun onLoggedChange(newLogged: Boolean) = _uiState.update { it.copy(isLoggedIn = newLogged) }
    fun onLoadingChange(newLoading: Boolean) = _uiState.update { it.copy(loading = newLoading) }

    private suspend fun checkSession()
    {
        onLoadingChange(true)
        // Espera a que isLogged retorne su valor.
        val loggedIn: Boolean = repository.isLogged()

        // Cuando se obtiene el valor, la corutina se desinterrumpe y se actualiza el estado.
        onLoggedChange(loggedIn)
        onLoadingChange(false)
    }

    companion object {
        fun factory(repository: AuthRepository) = viewModelFactory {
            initializer {
                SplashViewModel(repository)
            }
        }
    }
}