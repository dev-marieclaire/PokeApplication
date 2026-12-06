package com.example.pokeapi.ui.screens.pokemon

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pokeapi.data.remote.dto.PokemonDto
import com.example.pokeapi.ui.components.PokemonCard

@Composable
fun PokemonListView(
    modifier: Modifier = Modifier,
    viewModel: PokemonListViewModel = viewModel()
)
{
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(modifier)
    { padding ->
        when (state.isLoading) {
            true -> CircularProgressIndicator()
            else -> PokemonListViewContent(
                Modifier.fillMaxSize().padding(padding),
                state.selectedType,
                viewModel::onSelectedTypeChange,
                state.currentPokemonTypes,
                state.filteredPokemons
            )
        }
    }
}

@Composable
fun PokemonListViewContent(
    modifier: Modifier = Modifier,
    selectedPokemonType: String,
    onSelectedPokemonTypeChange: (String) -> Unit,
    availablePokemonTypes: List<String> = emptyList(),
    pokemonList: List<PokemonDto> = emptyList()
)
{
    Column(modifier.padding(8.dp))
    {
        LazyRow(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(4.dp))
        {
            item(everyAvaiablePokemon)
            {
                FilterChip(
                    selected = selectedPokemonType == everyAvaiablePokemon,
                    onClick = { onSelectedPokemonTypeChange(everyAvaiablePokemon) },
                    label = { Text(everyAvaiablePokemon) }
                )
            }
            // ViewModel debe tener una variable "Selected Pokemon"
            items(availablePokemonTypes)
            { item ->
                FilterChip(
                    selected = selectedPokemonType == item,
                    onClick = { onSelectedPokemonTypeChange(item) },
                    label = { Text(item) }
                )
            }
        }

        LazyColumn()
        {
            items(pokemonList)
            { item ->
                PokemonCard(
                    Modifier.fillMaxWidth(),
                    item.nombre,
                    item.sprite_url,
                    item.nivel,
                    item.tipo.split(",").map(String::trim)
                )
            }
        }
    }
}

@Preview
@Composable
fun PokemonListViewPreview()
{
    Scaffold()
    { padding ->
        var selectedPokemonType by rememberSaveable { mutableStateOf("Todos") }
        PokemonListViewContent(
            modifier = Modifier.fillMaxSize().padding(padding),
            selectedPokemonType,
            {}
        )
    }
}
