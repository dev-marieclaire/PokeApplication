package com.example.pokeapi.ui.screens.splash

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun SplashScreenView(
    modifier: Modifier = Modifier,
    onFinished: (Boolean) -> Unit,
    viewModel: SplashViewModel = viewModel()
)
{
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(state.isLoggedIn)
    { state.isLoggedIn?.let(onFinished) }

    Scaffold(modifier)
    { paddingValues ->
        Box(Modifier
            .fillMaxSize()
            .padding(paddingValues),
            contentAlignment = Alignment.Center
        )
        {
            when {
                state.loading -> CircularProgressIndicator()
                else -> Text("Cargando...")
            }
        }
    }
}

@Preview
@Composable
fun SplashScreenViewPreview()
{
    Surface {
        SplashScreenView(Modifier, {}, viewModel())
    }
}
