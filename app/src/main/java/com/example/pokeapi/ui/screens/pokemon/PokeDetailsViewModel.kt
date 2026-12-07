package com.example.pokeapi.ui.screens.pokemon

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.pokeapi.data.ApiResult
import com.example.pokeapi.data.remote.dto.MessageResponse
import com.example.pokeapi.data.remote.dto.PokemonDto
import com.example.pokeapi.data.repository.PokemonRepository
import com.example.pokeapi.ui.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class PokeDetailsUiState(
    val pokemon: PokemonDto? = null,
    val loading: Boolean,
    val deleted: Boolean = false,
    val error: String? = null
)

class PokeDetailsViewModel(private val repository: PokemonRepository, val pokeId: Int) : ViewModel()
{
    private val _uiState = MutableStateFlow<PokeDetailsUiState>(PokeDetailsUiState(null, true))
    val uiState: StateFlow<PokeDetailsUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch()
        {
            getPokemonDetails(pokeId)
        }
    }

    suspend fun getPokemonDetails(id: Int)
    {
        _uiState.update { it.copy(loading = true) }
        val result = repository.getPokemon(id)

        handlePokeDetailsResult(result)
    }

    private fun handlePokeDetailsResult(result: ApiResult<PokemonDto>)
    {
        when (result) {
            is ApiResult.Success -> _uiState.update { it.copy(pokemon = result.data, loading = false) }
            is ApiResult.Error -> _uiState.update { it.copy(loading = false) }
        }
    }

    fun onDeletePokemon(id: Int)
    {
        viewModelScope.launch {
            val result = repository.deletePokemon(id)

            handlePokemonDeleteResult(result)
        }
    }

    private fun handlePokemonDeleteResult(result: ApiResult<MessageResponse>)
    {
        when (result)
        {
            is ApiResult.Success -> _uiState.update { it.copy(deleted = true) }
            is ApiResult.Error -> _uiState.update { it.copy(error = result.message) }
        }
    }

    companion object
    {
        fun factory(repository: PokemonRepository, pokeId: Int) = viewModelFactory {
            initializer { PokeDetailsViewModel(repository, pokeId) }
        }
    }
}