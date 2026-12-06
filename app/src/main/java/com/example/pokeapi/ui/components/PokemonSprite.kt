package com.example.pokeapi.ui.components

import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import coil.compose.AsyncImage

@Composable
fun PokemonSprite(modifier: Modifier = Modifier, spriteResource: String?, pokemonName: String)
{
    AsyncImage(
        modifier = modifier,
        model = spriteResource,
        contentDescription = "Sprite de un " + pokemonName
    )
}

@Preview
@Composable
fun PokemonSpritePreview()
{
    PokemonSprite(
        Modifier.aspectRatio(1f),
        "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/1.png",
        "Bulbasur"
    )
}
