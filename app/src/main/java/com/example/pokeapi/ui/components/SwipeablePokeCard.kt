package com.example.pokeapi.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxState
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.material3.Text
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.pokeapi.data.remote.dto.PokemonDto

@Composable
fun SwipeablePokeCard(
    modifier: Modifier = Modifier,
    pokemon: PokemonDto,
    onDelete: (Int) -> Unit,
    onDetailsClick: (Int) -> Unit
)
{
    val dismissState = rememberSwipeToDismissBoxState(
        confirmValueChange = { value ->
            if (value == SwipeToDismissBoxValue.EndToStart) // Si el usuario hace un drag de derecha a izquierda
            {
                onDelete(pokemon.id) // Eliminar
                true // y devolver true al confirmValueChange
            }
            else false // false en caso de que el valor obtenido del parametro value no fuera EndToStart (es decir, que el scrolleo fuera parcial y no total).
        }
    )

    SwipeToDismissBox(
        dismissState,
        enableDismissFromStartToEnd = false,
        enableDismissFromEndToStart = true,
        backgroundContent = {
            if (dismissState.dismissDirection == SwipeToDismissBoxValue.EndToStart) // Si el usuario está arrastrando en la dirección deseada
            {
                Row(
                    Modifier
                        .fillMaxSize()
                        .background(MaterialTheme.colorScheme.errorContainer, RoundedCornerShape(16.dp))
                        .padding(8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.End),
                    verticalAlignment = Alignment.CenterVertically
                )
                {
                    Icon(Icons.Default.Close, null)
                    Text("Liberar")
                }
            }
        }
    )
    {
        PokemonCard(
            modifier.fillMaxSize(),
            pokemon.id,
            pokemon.nombre,
            pokemon.sprite_url,
            pokemon.nivel,
            pokemon.tipo.split(",").map(String::trim),
            onClick = { onDetailsClick(it) }
        )
    }
}