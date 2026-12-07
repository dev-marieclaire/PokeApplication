package com.example.pokeapi.ui.navigation

import androidx.activity.compose.LocalActivity
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.example.pokeapi.data.repository.AuthRepository
import com.example.pokeapi.di.AppContainer
import com.example.pokeapi.ui.components.PokeTrainerNavigationBar
import com.example.pokeapi.ui.screens.auth.LoginScreenView
import com.example.pokeapi.ui.screens.auth.LoginViewModel
import com.example.pokeapi.ui.screens.auth.RegisterScreenView
import com.example.pokeapi.ui.screens.auth.RegisterViewModel
import com.example.pokeapi.ui.screens.pokemon.CatchPokemonScreenView
import com.example.pokeapi.ui.screens.pokemon.CatchPokemonViewModel
import com.example.pokeapi.ui.screens.pokemon.PokeDetailsScreenView
import com.example.pokeapi.ui.screens.pokemon.PokeDetailsViewModel
import com.example.pokeapi.ui.screens.pokemon.PokemonEditScreenView
import com.example.pokeapi.ui.screens.pokemon.PokemonEditViewModel
import com.example.pokeapi.ui.screens.pokemon.PokemonListView
import com.example.pokeapi.ui.screens.pokemon.PokemonListViewModel
import com.example.pokeapi.ui.screens.splash.SplashScreenView
import com.example.pokeapi.ui.screens.splash.SplashViewModel
import kotlinx.serialization.Serializable

@Composable
fun PokeTrainerNavigation(container: AppContainer)
{
    val backStack = rememberNavBackStack(Splash)
    val navigator = remember(backStack) { Navigator(backStack) }
    val activity = LocalActivity.current

    val isLoggedIn by container.authRepository.isLoggedIn.collectAsStateWithLifecycle(initialValue = true)

    LaunchedEffect(isLoggedIn)
    {
        if (!isLoggedIn && navigator.current !in listOf(Splash, Login, Register))
            navigator.replaceAll(Login)
    }

    val currentTab = TopLevelDestination.entries.find { it.key == navigator.current }

    Scaffold(
        bottomBar = {
            if (currentTab != null)
                PokeTrainerNavigationBar(
                    selected = currentTab,
                    onSelect = navigator::switchTab
                )
        },
        contentWindowInsets = WindowInsets(0)
    )
    { paddingValues ->
        NavDisplay(
            backStack = backStack,
            onBack = { if (!navigator.goBack()) activity?.finish() },
            modifier = Modifier.padding(paddingValues),
            entryDecorators = listOf(
                rememberSaveableStateHolderNavEntryDecorator(), // rememberSaveable por pantalla
                rememberViewModelStoreNavEntryDecorator()
            ),
            entryProvider = entryProvider {
                entry<Splash>
                {
                    val splashViewModel: SplashViewModel = viewModel(
                        factory = SplashViewModel.factory(container.authRepository)
                    )
                    SplashScreenView(
                        Modifier.fillMaxSize(),
                        { logged ->
                            navigator.replaceAll(
                                if (logged) MyPokemon
                                else Login
                            )
                        },
                        splashViewModel
                    )
                }

                entry<Login>
                {
                    val loginViewModel: LoginViewModel = viewModel(
                        factory = LoginViewModel.factory(container.authRepository)
                    )
                    LoginScreenView(
                        viewModel = loginViewModel,
                        onLoggedIn = { navigator.replaceAll(MyPokemon) },
                        onRegisterClick = { navigator.navigate(Register) }
                    )
                }

                entry<Register>
                {
                    val registerViewModel: RegisterViewModel = viewModel(
                        factory = RegisterViewModel.factory(container.authRepository)
                    )
                    RegisterScreenView(
                        viewModel = registerViewModel,
                        onLoggedIn = { navigator.replaceAll(MyPokemon) },
                        onGoBack = { navigator.goBack() }
                    )
                }

                entry<MyPokemon>
                {
                    val myPokemonViewModel: PokemonListViewModel = viewModel(
                        factory = PokemonListViewModel.factory(container.pokemonRepository)
                    )

                    PokemonListView(
                        viewModel = myPokemonViewModel,
                        onAddClick = { navigator.navigate(CreatePokemon) },
                        onDetailsClick = { navigator.navigate(PokemonDetail(it)) }
                    )
                }

                entry<CreatePokemon>
                {
                    val catchPokemonViewModel: CatchPokemonViewModel = viewModel(
                        factory = CatchPokemonViewModel.factory(container.pokemonRepository)
                    )

                    CatchPokemonScreenView(
                        viewModel = catchPokemonViewModel,
                        onGetBack = { navigator.goBack() }
                    )
                }

                entry<PokemonDetail>
                { key ->
                    val pokeDetailsViewModel: PokeDetailsViewModel = viewModel(
                        factory = PokeDetailsViewModel.factory(container.pokemonRepository, key.id)
                    )

                    PokeDetailsScreenView(
                        viewModel = pokeDetailsViewModel,
                        onGetBack = { navigator.goBack() },
                        onEditView = { navigator.navigate(EditPokemon(key.id)) },
                        onTrainerDetails = { }
                    )
                }

                entry<EditPokemon>
                { key ->
                    val pokemonEditViewModel: PokemonEditViewModel = viewModel(
                        factory = PokemonEditViewModel.factory(container.pokemonRepository)
                    )

                    PokemonEditScreenView(
                        Modifier,
                        pokemonEditViewModel,
                        key.id,
                        { navigator.replaceAll(MyPokemon) }
                    )
                }
            }
        )
    }
}
