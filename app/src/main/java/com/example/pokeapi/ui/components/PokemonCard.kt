package com.example.pokeapi.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pokeapi.ui.theme.primary

@Composable
fun PokemonCard(
    modifier: Modifier = Modifier,
    id: Int,
    name: String,
    imageURL: String?,
    level: Int,
    typeList: List<String>, // Creo que es mejor reconsiderar el enum mapeado.,
    onClick: (Int) -> Unit
)
{
    ElevatedCard(modifier = modifier,
        onClick = { onClick(id) }
    )
    {
        Row(Modifier.fillMaxWidth().padding(12.dp), horizontalArrangement = Arrangement.spacedBy(12.dp))
        {
//            PokeSprite
            if (imageURL != null) PokemonSprite(Modifier.weight(1/3f).aspectRatio(1f), imageURL, name)
            else Box(Modifier.weight(1/3f).aspectRatio(1f))

            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp))
            {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween)
                {
                    Text(name, fontSize = 24.sp)
                    Text("Lvl. " + level.toString())
                }

                Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                )
                {
                    typeList.forEach()
                    { type ->
                        TypeChip(
                            modifier = Modifier,
                            { Text(type) },
                            color = Color(0x5500FF33),
                            borderColor = Color(0x33000000)
                        )
                    }
                }

                LinearProgressIndicator(
                    modifier = Modifier.fillMaxWidth(),
                    progress = level / 100f,
                    color = primary
                )
            }
        }
    }
}

@Preview
@Composable
fun PokemonCardPreview()
{
    Surface()
    {
        PokemonCard(
            Modifier.fillMaxWidth(),
            5,
            "Bulbasur",
            "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/1.png",
            5,
            listOf("Planta", "Veneno"),
            {}
        )
    }
}
