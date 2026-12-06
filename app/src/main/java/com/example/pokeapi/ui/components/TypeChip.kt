package com.example.pokeapi.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.pokeapi.ui.theme.fireTypeChip

@Composable
fun TypeChip(
    modifier: Modifier = Modifier,
    text: @Composable () -> Unit,
    color: Color,
    borderColor: Color
)
{
    Surface(modifier = Modifier
        .background(color)
        .border(1.dp,
            borderColor,
            RoundedCornerShape(16))
        .padding(8.dp)
        .clip(RoundedCornerShape(16))
    )
    { text() }
}

@Preview
@Composable
fun TypeChipPreview()
{
    TypeChip(
        Modifier,
        { Text("Fuego") },
        color = fireTypeChip,
        borderColor = Color(0xFF000000)
    )
}
