package com.example.pokeapi.ui.screens.pokemon

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.pokeapi.data.ApiResult
import com.example.pokeapi.data.remote.dto.PokemonDto
import com.example.pokeapi.data.remote.dto.StorePokemonRequest
import com.example.pokeapi.data.remote.dto.UpdatePokemonRequest
import com.example.pokeapi.data.repository.PokemonRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch


data class PokemonEditUiState(
    val name: String = "",
    val type: String = "",
    val level: Int = 5,
    val isLoading: Boolean = false,
)
{
    val nameError: String?
        get() = when {
//            name.isBlank() -> "El nombre no puede estar vacío."
            name.length < 3 -> "El nombre debe contener al menos tres letras."
            else -> null
        }
    val typeError: String?
        get() = when {
//            type.isBlank() -> "Los tipos no pueden estar vacíos."
            type.length < 3 -> "El nombre debe contener al menos tres letras."
            type.contains(" ") -> "Los tipos no deben tener espacios, ¡deben estar separados por comas!"
            else -> null
        }

    val levelError: String?
        get() = when {
            level < 1 -> "El nivel no puede ser menor a 1."
            level > 100 -> "El nivel no puede ser mayor a 100"
            else -> null
        }

    fun validateForm(): Boolean = nameError == null && typeError == null && levelError == null
}

class PokemonEditViewModel(private val repository: PokemonRepository) : ViewModel()
{
    private val _uiState = MutableStateFlow(CatchPokemonUiState())
    val uiState: StateFlow<CatchPokemonUiState> = _uiState.asStateFlow()

    fun onNameChange(name: String) = _uiState.update { it.copy(name.trim()) }
    fun onTypeChange(type: String) = _uiState.update { it.copy(type = type.trim()) }
    fun onLevelChange(level: Int) = _uiState.update { it.copy(level = level) }
    fun onLoadingChange(loading: Boolean) = _uiState.update { it.copy(isLoading = loading) }

    fun onEdit(id: Int)
    { if (uiState.value.validateForm()) makePokemonEdit(id) }

    fun makePokemonEdit(id: Int)
    {
        viewModelScope.launch {
            onLoadingChange(true)
            val editPoketMonsterRequest = UpdatePokemonRequest(
                uiState.value.name,
                uiState.value.type,
                uiState.value.level
            )

            val result = repository.updatePokemon(id, editPoketMonsterRequest)

            handleCreateResult(result)
        }
    }

    private fun handleCreateResult(result: ApiResult<PokemonDto>)
    {
        when (result)
        {
            is ApiResult.Success -> {
                _uiState.update()
                { it.copy(isLoading = false) }
            }
            is ApiResult.Error -> {
                _uiState.update()
                { it.copy() }
            }
        }
    }

    companion object
    {
        fun factory(repository: PokemonRepository) = viewModelFactory {
            initializer { PokemonEditViewModel(repository) }
        }
    }
}
