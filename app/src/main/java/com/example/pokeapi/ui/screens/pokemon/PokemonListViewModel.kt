package com.example.pokeapi.ui.screens.pokemon

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.pokeapi.data.ApiResult
import com.example.pokeapi.data.remote.dto.MessageResponse
import com.example.pokeapi.data.remote.dto.PageResponse
import com.example.pokeapi.data.remote.dto.PokemonDto
import com.example.pokeapi.data.repository.AuthRepository
import com.example.pokeapi.data.repository.PokemonRepository
import com.example.pokeapi.ui.UiState
import com.example.pokeapi.ui.screens.auth.LoginViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

enum class PokemonType()
{
    Todos,
    Fuego,
    Agua,
    Planta,
    Electrico,
    Veneno,
    Normal,
    Psiquico,
    Hielo,
    Lucha,
    Tierra,
    Volador,
    Bicho,
    Roca,
    Fantasma,
    Dragon,
    Siniestro,
    Acero,
    Hada
}

val everyAvaiablePokemon = "Todos"

data class PokemonListUiState(
    val isLoading: Boolean = true,
    val error: String? = null,
    val pokemons: List<PokemonDto> = emptyList(),
    val selectedType: String = PokemonType.Todos.name
)
{
    // Necesito conocer el listado de los tipos de pokemon disponibles.
    // El servidor devuelve una lista de tipos por pokemon, pues un pokemon - muchos tipos.
    // Están separados por comas, pero como es un listado de pokemones, sería como una
    // lista dentro de otra lista.
    val currentPokemonTypes: List<String>
        get() = pokemons
            .flatMap { it.tipo.split(",").map(String::trim) } // flatMap es una función "compuesta", como lo que la función retorna es una lista, con map terminaríamos creando una lista de listas, muy inconveniente. Lo que hace flat es aplanar los datos para evitar tener una lista de listas.
            .filter { it.isNotEmpty() } // Descarta los elementos vacíos.
            .distinct() // Asegura que no haya redundancias.

    // Necesito filtrar a los pokemones por tipo a partir de los tipos que sé que tengo,
    // un pokemon puede tener muchos tipos.
    val filteredPokemons: List<PokemonDto>
        get() = if (selectedType == everyAvaiablePokemon) pokemons
        else pokemons.filter { pokemon ->
            selectedType in pokemon.tipo.split(",").map(String::trim)
        }
}

class PokemonListViewModel(private val repository: PokemonRepository) : ViewModel()
{
    private val _uiState = MutableStateFlow<PokemonListUiState>(PokemonListUiState())
    val uiState: StateFlow<PokemonListUiState> = _uiState.asStateFlow()

    private val _messages = MutableSharedFlow<String>()
    val messages: SharedFlow<String> = _messages.asSharedFlow()

    init {
        load()
    }

    fun load()
    {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }

            val result = repository.getMyPokemon() // Este método devuelve un ApiResult<PageResponse<PokemonDto>>
            handleMyPokemonLoadResult(result)
        }
    }

    fun removePokemonById(id: Int) = _uiState.update()
    {
        it.copy(
            pokemons = it.pokemons.filterNot { it.id == id } // Lista nueva de pokemons, exceptuando al que coincide en ID.
        )
    }

    fun handleMyPokemonLoadResult(result: ApiResult<PageResponse<PokemonDto>>)
    {
        when (result)
        {
            is ApiResult.Success -> _uiState.update { it.copy(isLoading = false, pokemons = result.data.data) }
            is ApiResult.Error -> _uiState.update { it.copy(isLoading = false, error = result.message) }
        }
    }

    fun onSelectedTypeChange(type: String) = _uiState.update { it.copy(selectedType = type) }

    fun onDeletePokemon(id: Int)
    {
        viewModelScope.launch {
            val result = repository.deletePokemon(id)

            handlePokemonDeleteResult(result, id)
        }
    }

    fun deletePokemon(id: Int) = _uiState.update()
    {
        it.copy(
            pokemons = it.pokemons.filterNot { it.id == id } // Genera una nueva lista pero sin el pokemon con el ID pasado como parámetro.
        )
    }

    fun handlePokemonDeleteResult(result: ApiResult<MessageResponse>, id: Int)
    {
        when (result)
        {
            is ApiResult.Success -> deletePokemon(id)
            is ApiResult.Error -> _uiState.update { it.copy(isLoading = false, error = result.message) }
        }
    }

    companion object
    {
        fun factory(repository: PokemonRepository) = viewModelFactory {
            initializer { PokemonListViewModel(repository) }
        }
    }
}
