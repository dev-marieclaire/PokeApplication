package com.example.pokeapi.ui.screens.pokemon

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CatchingPokemon
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun PokemonEditTopBar(
    modifier: Modifier = Modifier,
    onClose: () -> Unit,
    title: @Composable () -> Unit
)
{
    Row(modifier, verticalAlignment = Alignment.CenterVertically)
    {
        IconButton(onClick = onClose)
        { Icon(Icons.Default.Close, null) }

        title()
    }
}

@Composable
fun PokemonEditScreenView(
    modifier: Modifier = Modifier,
    viewModel: PokemonEditViewModel = viewModel(),
    pokeId: Int,
    onGetBack: () -> Unit
)
{
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    PokemonEditScreenViewContents(
        modifier.padding(8.dp),
        pokeId,
        state.name,
        state.nameError,
        state.type,
        state.typeError,
        state.level,
        state.levelError,
        state.isLoading,
        onNameChange = viewModel::onNameChange,
        onTypeChange = viewModel::onTypeChange,
        onLevelChange = viewModel::onLevelChange,
        onEdit = viewModel::onEdit,
        onGetBack = onGetBack
    )
}

@Composable
fun PokemonEditScreenViewContents(
    modifier: Modifier = Modifier,
    id: Int,
    name: String,
    nameError: String?,
    type: String,
    typeError: String?,
    level: Int,
    levelError: String?,
    loading: Boolean,
    onNameChange: (String) -> Unit,
    onTypeChange: (String) -> Unit,
    onLevelChange: (Int) -> Unit,
    onEdit: (Int) -> Unit,
    onGetBack: () -> Unit
)
{
    Scaffold(
        modifier,
        topBar = {
            PokemonEditTopBar(
                modifier = Modifier.fillMaxWidth(),
                onGetBack
            )
            { Text("Capturar Pokémon") }
        }
    )
    { padding ->
        Column(Modifier.padding(padding), verticalArrangement = Arrangement.spacedBy(8.dp))
        {
            OutlinedTextField(
                modifier = Modifier.fillMaxWidth(),
                value = name,
                onValueChange = { onNameChange(it) },
                label = { Text("Pokénombre") },
                placeholder = { Text("Ingrese el nombre del Pokémon aquí.") },
                enabled = !loading,
                isError = nameError != null,
                supportingText = { nameError?.let { Text(it) } }
            )

            OutlinedTextField(
                modifier = Modifier.fillMaxWidth(),
                value = type,
                onValueChange = { onTypeChange(it) },
                label = { Text("Tipo") },
                placeholder = { Text("Ingrese los tipos del Pokémon aquí.") },
                enabled = !loading,
                isError = typeError != null,
                supportingText = { typeError?.let { Text(it) } }
            )

            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween)
            {
                Text("Nivel")
                Text(level.toString())
            }

            Slider(
                level.toFloat(),
                { onLevelChange(it.toInt()) },
                Modifier.fillMaxWidth(),
                enabled = !loading,
                valueRange = 1f..100f
            )

            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween)
            {
                Text("1")
                Text("100")
            }

            Button(
                onClick = {
                    onEdit(id)
                    onGetBack()
                },
                Modifier.fillMaxWidth())
            {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp))
                {
                    Icon(Icons.Default.CatchingPokemon, null)
                    Text("Capturar")
                }
            }
        }
    }
}