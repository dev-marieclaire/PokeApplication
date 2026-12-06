package com.example.pokeapi.ui.screens.auth

import android.util.Patterns
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.pokeapi.data.ApiResult
import com.example.pokeapi.data.remote.dto.RegisterRequest
import com.example.pokeapi.data.remote.dto.TrainerDto
import com.example.pokeapi.data.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class RegisterUiState(
    val name: String = "",
    val email: String = "",
    val region: String = "",
    val password: String = "",
    val passwd_confirmation: String = "",
    val isLoading: Boolean = false,
    val isLoggedIn: Boolean = false,
    val errorMessage: String? = null,
)
{
    val nameError: String?
        get() = when
        {
            name.isBlank() -> "El nombre no debe estar vacío."
            name.length < 3 -> "El nombre debe contener al menos 3 carácteres."
            else -> null
        }

    val emailError: String?
        get() = when
        {
            email.isBlank() -> "El correo no debe estar vacío."
            !Patterns.EMAIL_ADDRESS.matcher(email).matches() -> "Ingrese un correo válido."
            else -> null
        }

    val regionError: String?
        get() = when
        {
            region.isBlank() -> "La region no puede estar vacía."
            else -> null
        }

    val passwordError: String?
        get() = when
        {
            password.isBlank() -> "La contraseña no debe estar vacía."
            password.length < 8 -> "La contraseña debe contener al menos 8 carácteres."
            else -> null
        }

    val passwdConfirmationError: String?
        get() = when
        {
            passwd_confirmation.isBlank() -> "La contraseña no debe estar vacía."
            passwd_confirmation != password -> "Las contraseñas deben coincidir."
            else -> null
        }

    fun validateForm(): Boolean { return emailError == null && passwordError == null && passwdConfirmationError == null}
}

class RegisterViewModel(private val repository: AuthRepository) : ViewModel()
{
    private val _uiState = MutableStateFlow(RegisterUiState())
    val uiState: StateFlow<RegisterUiState> = _uiState.asStateFlow()

    fun onNameChange(name: String) = _uiState.update()
    { it.copy(name = name) }

    fun onEmailChange(email: String) = _uiState.update()
    { it.copy(email = email) }

    fun onRegionChange(region: String) = _uiState.update()
    { it.copy(region = region) }

    fun onPasswordChange(password: String) = _uiState.update()
    { it.copy(password = password) }

    fun onPasswdConfirmationChange(password: String) = _uiState.update()
    { it.copy(passwd_confirmation = password) }

    fun validateForm(): Boolean
    { return _uiState.value.validateForm() }

    fun onRegisterClick()
    { if (_uiState.value.validateForm()) executeRegister() }

    private fun executeRegister()
    {
        viewModelScope.launch {
            // cambia el estado a "cargando"
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }

            // Crea el body request.
            val request: RegisterRequest = RegisterRequest(
                _uiState.value.name,
                _uiState.value.email,
                _uiState.value.password,
                _uiState.value.passwd_confirmation,
                _uiState.value.region
            )
            val result = repository.register(request)

            handleRegisterResult(result)
        }
    }

    private fun handleRegisterResult(result: ApiResult<TrainerDto>)
    {
        when (result)
        {
            is ApiResult.Success -> {
                _uiState.update()
                { it.copy(isLoading = false, isLoggedIn = true) }
            }
            is ApiResult.Error -> {
                _uiState.update()
                { it.copy(isLoading = false, errorMessage = result.message) }
            }
        }
    }

    companion object {
        fun factory(repository: AuthRepository) = viewModelFactory {
            initializer { RegisterViewModel(repository) }
        }
    }
}