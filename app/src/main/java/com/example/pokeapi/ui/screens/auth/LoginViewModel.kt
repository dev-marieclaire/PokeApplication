package com.example.pokeapi.ui.screens.auth

import android.util.Patterns
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.pokeapi.data.ApiResult
import com.example.pokeapi.data.remote.dto.TrainerDto
import com.example.pokeapi.data.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class LoginUiState(
    val email: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    val isLoggedIn: Boolean = false,
    val errorMessage: String? = null,
)
{
    val emailError: String?
        get() = when {
            email.isBlank() -> "El correo no debe estar vacío."
            !Patterns.EMAIL_ADDRESS.matcher(email).matches() -> "Ingrese un correo válido."
            else -> null
        }

    val passwordError: String?
        get() = when {
            password.isBlank() -> "La contraseña no debe estar vacía."
            password.length < 8 -> "La contraseña debe contener al menos 8 caracteres." // 👈 fix
            else -> null
        }

    fun validateForm(): Boolean = emailError == null && passwordError == null
}

class LoginViewModel(private val repository: AuthRepository) : ViewModel() {

    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    fun onEmailChange(email: String) = _uiState.update { it.copy(email = email) }
    fun onPasswordChange(password: String) = _uiState.update { it.copy(password = password) }

    fun onLoginClick()
    { if (_uiState.value.validateForm()) executeLogin() }

    private fun executeLogin()
    {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            val result = repository.login(_uiState.value.email, _uiState.value.password)
            handleLoginResult(result)
        }
    }

    private fun handleLoginResult(result: ApiResult<TrainerDto>)
    {
        when (result) {
            is ApiResult.Success -> _uiState.update {
                it.copy(isLoading = false, isLoggedIn = true)
            }
            is ApiResult.Error -> _uiState.update {
                it.copy(isLoading = false, errorMessage = result.message)
            }
        }
    }

    companion object {
        fun factory(repository: AuthRepository) = viewModelFactory {
            initializer { LoginViewModel(repository) }
        }
    }
}