package com.example.pokeapi.ui.screens.pokemon

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxState
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pokeapi.data.remote.dto.PokemonDto
import com.example.pokeapi.ui.components.PokemonCard
import com.example.pokeapi.ui.components.SwipeablePokeCard

@Composable
fun PokemonListTopBar(
    modifier: Modifier = Modifier,
    title: @Composable () -> Unit,
    subtitle: @Composable () -> Unit,
    // Elevacion del Estado.
    onRefresh: () -> Unit,
)
{
    Row(modifier, horizontalArrangement = Arrangement.SpaceBetween)
    {
        Column()
        {
            title()
            subtitle()
        }

        IconButton(onClick = onRefresh)
        { Icon(Icons.Default.Refresh, null) }
    }
}

@Composable
fun PokemonListView(
    modifier: Modifier = Modifier,
    viewModel: PokemonListViewModel = viewModel(),
    onAddClick: () -> Unit,
    onDetailsClick: (Int) -> Unit
)
{
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    
    when (state.isLoading) {
        true -> CircularProgressIndicator()
        else -> PokemonListViewContent(
            modifier
                .fillMaxSize()
                .padding(8.dp),
            state.isLoading,
            state.selectedType,
            state.currentPokemonTypes,
            state.filteredPokemons,
            viewModel::onSelectedTypeChange,
            onAddClick,
            { onDetailsClick(it) },
            viewModel::onDeletePokemon,
            viewModel::load
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PokemonListViewContent(
    modifier: Modifier = Modifier,
    loading: Boolean,
    selectedPokemonType: String,
    availablePokemonTypes: List<String> = emptyList(),
    pokemonList: List<PokemonDto> = emptyList(),
    // Elevaciones de estado
    onSelectedPokemonTypeChange: (String) -> Unit,
    onAddClick: () -> Unit,
    onDetailsClick: (Int) -> Unit,
    onDelete: (Int) -> Unit,
    onRefresh: () -> Unit
)
{
    Scaffold(modifier,
        topBar = {
            PokemonListTopBar(Modifier.fillMaxWidth(),
                title = { Text("Mi equipo", fontSize = 24.sp) },
                subtitle = { Text(pokemonList.size.toString() + " Pokémon capturados") },
                onRefresh = onRefresh
            )
        },
        floatingActionButton = {
            // Botón flotante para cambiar a la pantalla de capturar.
            ExtendedFloatingActionButton(
                onClick = onAddClick,
                icon = { Icon(Icons.Default.Add, null) },
                text = { Text("Capturar") },
            )
        }
    )
    { padding ->
        Column(modifier.padding(padding))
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

            PullToRefreshBox(
                loading,
                onRefresh,
                Modifier.weight(1f).fillMaxWidth(),
            )
            {
                LazyColumn()
                {
                    items(pokemonList, key = { it.id })
                    { item ->
                        SwipeablePokeCard(
                            Modifier,
                            item,
                            { onDelete(it) },
                            { onDetailsClick(it) }
                        )
                    }
                }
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
            modifier = Modifier.padding(padding),
            false,
            selectedPokemonType = selectedPokemonType,
            availablePokemonTypes = listOf(),
            pokemonList = listOf(),
            onSelectedPokemonTypeChange = {},
            onAddClick = {},
            {},
            {},
            {}
        )
    }
}
