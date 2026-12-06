package com.example.pokeapi.ui.screens.pokemon

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun PokemonListView(
    modifier: Modifier = Modifier,
    viewModel: PokemonListViewModel = viewModel()
)
{
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold()
    { padding ->
        when (state.isLoading) {
            true -> CircularProgressIndicator()
            else -> PokemonListViewContent(
                Modifier.fillMaxSize().padding(padding),
                state.selectedType,
                viewModel::onSelectedTypeChange,
                state.currentPokemonTypes
            )
        }
    }
}

@Composable
fun PokemonListViewContent(
    modifier: Modifier = Modifier,
    selectedPokemonType: String,
    onSelectedPokemonTypeChange: (String) -> Unit,
    availablePokemonTypes: List<String> = emptyList()
)
{
    Box(modifier.padding(8.dp))
    {
        Row(Modifier.fillMaxWidth())
        {
            FilterChip(
                selected = selectedPokemonType == everyAvaiablePokemon,
                onClick = { onSelectedPokemonTypeChange(everyAvaiablePokemon) },
                label = { Text(everyAvaiablePokemon) }
            )
            // ViewModel debe tener una variable "Selected Pokemon"
            availablePokemonTypes.forEach()
            { item ->
                FilterChip(
                    selected = selectedPokemonType == item,
                    onClick = { onSelectedPokemonTypeChange(item) },
                    label = { Text(item) }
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
