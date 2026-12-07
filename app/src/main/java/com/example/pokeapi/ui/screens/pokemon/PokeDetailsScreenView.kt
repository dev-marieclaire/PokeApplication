package com.example.pokeapi.ui.screens.pokemon

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowForwardIos
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pokeapi.data.remote.dto.PokemonDto
import com.example.pokeapi.data.remote.dto.TrainerDto
import com.example.pokeapi.ui.UiState
import com.example.pokeapi.ui.components.PokemonSprite
import com.example.pokeapi.ui.theme.PokeApiTheme
import com.example.pokeapi.ui.theme.primary

@Composable
fun PokeDetailsTopApp(
    modifier: Modifier = Modifier,
    onGetBack: () -> Unit,
    onEditView: () -> Unit,
    onDelete: () -> Unit
)
{
    Row(modifier, horizontalArrangement = Arrangement.spacedBy(16.dp))
    {
        IconButton(onClick = onGetBack) { Icon(Icons.Default.ArrowBack, null) }

        Spacer(Modifier.weight(1f))

        IconButton(onClick = onEditView) { Icon(Icons.Default.Edit, null) }
        IconButton(onClick = onDelete) { Icon(Icons.Default.Delete, null) }
    }
}

@Composable
fun PokeDetailsScreenView(
    modifier: Modifier = Modifier,
    viewModel: PokeDetailsViewModel = viewModel(),
    onGetBack: () -> Unit,
    onEditView: () -> Unit,
    onTrainerDetails: (Int) -> Unit
)
{
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    // Cuando deleted sea true, el LaunchedEffect retrocederá a la pantalla de mis pokemones
    LaunchedEffect(state.deleted) { if (state.deleted) onGetBack() }

    when
    {
        state.loading -> {
            CircularProgressIndicator()
        }
        state.pokemon != null -> {
            // state.data es de tipo PokemonDto
            PokeDetailsScreenViewContents(
                modifier.padding(8.dp),
                pokemon = state.pokemon!!, // !! sirve para indicar que ya verificamos y validamos que el valor no fuera nulo.
                trainer = null,
                onGetBack,
                onEditView,
                onDelete = { viewModel.onDeletePokemon(state.pokemon!!.id) },
                { onTrainerDetails(it) }
            )
        }
        state.error != null -> { Text("Error: ${state.error}") }
    }
}

@Composable
fun PokeDetailsScreenViewContents(
    modifier: Modifier = Modifier,
    pokemon: PokemonDto,
    trainer: TrainerDto?,
    onGetBack: () -> Unit,
    onEditView: () -> Unit,
    onDelete: () -> Unit,
    onTrainerDetails: (Int) -> Unit
)
{
    Scaffold(
        topBar = {
            PokeDetailsTopApp(Modifier.fillMaxWidth(),
                onGetBack,
                onEditView,
                onDelete
            )
        }
    )
    { padding ->
        Column(
            modifier.padding(padding),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        )
        {
            PokemonSprite(
                Modifier.aspectRatio(1f),
                pokemon.sprite_url,
                pokemon.nombre
            )

            Text(pokemon.nombre, fontSize = 32.sp)

            Card(Modifier.fillMaxWidth())
            {
                Column(Modifier.fillMaxWidth().padding(12.dp))
                {
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween)
                    {
                        Text("Nivel")
                        Text(pokemon.nivel.toString() + "/100")
                    }

                    LinearProgressIndicator(
                        pokemon.nivel / 100f,
                        modifier = Modifier.fillMaxWidth(),
                        color = primary
                    )
                }
            }

            OutlinedCard()
            {
                Column(Modifier.fillMaxWidth().padding(8.dp))
                {
                    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically)
                    {
                        Column(Modifier.weight(1f))
                        {
                            Text("Entrenador")
                            trainer?.let { Text(it.name) }
                        }

                        IconButton(onClick = { onTrainerDetails(pokemon.user_id) })
                        { Icon(Icons.Default.ArrowForwardIos, null) }
                    }

                    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically)
                    {
                        Column(Modifier.weight(1f))
                        {
                            Text("Región")
                            trainer?.let { Text(it.region) }
                        }
                    }

                    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically)
                    {
//                        Column(Modifier.fillMaxWidth())
//                        {
//                            Text("Capturado")
//                            trainer?.let { Text(trainer.) }
//                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PokeDetailsScreenViewContentsPreview() {
    // Creamos un Pokémon de prueba (Mock)
    val mockPokemon = PokemonDto(
        id = 1,
        nombre = "Oshawott",
        sprite_url = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/501.png",
        nivel = 46,
        tipo = "Water",
        user_id = 123 // Ajusta esto según los campos reales de tu PokemonDto
    )

    // Envolvemos en tu tema (reemplaza PokeApiTheme por el nombre de tu tema)
    PokeApiTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            PokeDetailsScreenViewContents(
                modifier = Modifier.fillMaxSize(),
                pokemon = mockPokemon,
                trainer = null,
                onGetBack = {},
                onEditView = {},
                onDelete = {},
                onTrainerDetails = {}
            )
        }
    }
}
