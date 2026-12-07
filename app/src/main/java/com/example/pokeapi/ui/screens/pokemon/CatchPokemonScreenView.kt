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
import androidx.compose.material3.SliderColors
import androidx.compose.material3.SliderState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun CatchPokemonTopBar(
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
fun CatchPokemonScreenView(
    modifier: Modifier = Modifier,
    viewModel: CatchPokemonViewModel = viewModel(),
    onGetBack: () -> Unit
)
{
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    CatchPokemonScreenViewContents(
        modifier.padding(8.dp),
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
        goCatchIt = viewModel::goCatchEm,
        onGetBack = onGetBack,

    )
}

@Composable
fun CatchPokemonScreenViewContents(
    modifier: Modifier = Modifier,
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
    goCatchIt: () -> Unit,
    onGetBack: () -> Unit
)
{
    Scaffold(
        modifier,
        topBar = {
            CatchPokemonTopBar(
                modifier = Modifier.fillMaxWidth(),
                onGetBack
            )
            { Text("Editar Pokémon") }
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
                    goCatchIt()
                    onGetBack()
                },
                Modifier.fillMaxWidth())
            {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp))
                {
                    Icon(Icons.Default.CatchingPokemon, null)
                    Text("Editar")
                }
            }
        }
    }
}

@Preview
@Composable
fun CatchPokemonScreenViewPeview()
{
    CatchPokemonScreenViewContents(
        Modifier,
        "Sylveon",
        null,
        "Fairy",
        null,
        5,
        null,
        false,
        {},
        {},
        {},
        {},
        {},
        )
}
