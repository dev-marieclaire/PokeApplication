package com.example.pokeapi.ui.screens.auth

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pokeapi.R

@Composable
fun RegisterScreenView(
    modifier: Modifier = Modifier,
    viewModel: RegisterViewModel = viewModel(),
    onLoggedIn: () -> Unit,
    onGoBack: () -> Unit
) {
    // Estado proveedor de variables.
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(state.isLoggedIn)
    { if (state.isLoggedIn) onLoggedIn() }

    RegisterScreenContent(
        name = state.name,
        nameError = state.nameError,
        email = state.email,
        emailError = state.emailError,
        region = state.region,
        regionError = state.regionError,
        password = state.password,
        passwordError = state.passwordError,
        passwdConfirmation = state.passwd_confirmation,
        passwdConfirmationError = state.passwdConfirmationError,
        errorMessage = state.errorMessage,
        onNameChange = viewModel::onNameChange,
        onEmailChange = viewModel::onEmailChange,
        onRegionChange = viewModel::onRegionChange,
        onPasswordChange = viewModel::onPasswordChange,
        onPasswdConfirmationChange = viewModel::onPasswdConfirmationChange,
        onRegister = viewModel::onRegisterClick,
        onGoBack = onGoBack,
        modifier = modifier
    )
}

@Composable
fun RegisterScreenContent(
    modifier: Modifier = Modifier,
    // Variables, SOLO LECTURA
    name: String,
    nameError: String?,
    email: String,
    emailError: String?,
    region: String,
    regionError: String?,
    password: String,
    passwordError: String?,
    passwdConfirmation: String,
    passwdConfirmationError: String?,
    errorMessage: String?,
    // Elevaciones de estado.
    onNameChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onRegionChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onPasswdConfirmationChange: (String) -> Unit,
    onRegister: () -> Unit,
    onGoBack: () -> Unit
)
{
    Scaffold(modifier = modifier)
    { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        )
        {
            Row(
                Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            )
            {
                IconButton(onClick = onGoBack)
                { Icon(Icons.Filled.ArrowBack, null) }

                Text("Crear cuenta", fontSize = 24.sp)
            }

            OutlinedTextField(
                value = name,
                onValueChange = onNameChange,
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                isError = nameError != null,
                label = { Text("Nombre") },
                placeholder = { Text("Ingrese el nombre aquí.") },
                supportingText = { nameError?.let { Text(it) } }
            )

            OutlinedTextField(
                value = email,
                onValueChange = onEmailChange,
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                isError = emailError != null,
                label = { Text("Correo electrónico") },
                placeholder = { Text("Ingrese correo electrónico aquí") },
                supportingText = { emailError?.let { Text(it) } }
            )

            OutlinedTextField(
                value = region,
                onValueChange = onRegionChange,
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                isError = regionError != null,
                label = { Text("Región") },
                placeholder = { Text("Esto debería ser un dropdown menu") },
                supportingText = { regionError?.let { Text(it) } }
            )

            OutlinedTextField(
                value = password,
                onValueChange = onPasswordChange,
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                isError = passwordError != null,
                visualTransformation = PasswordVisualTransformation(),
                label = { Text("Contraseña") },
                placeholder = { Text("Ingrese contraseña aquí.") },
                supportingText = { passwordError?.let { Text(it) } }
            )

            OutlinedTextField(
                value = passwdConfirmation,
                onValueChange = onPasswdConfirmationChange,
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                isError = passwdConfirmationError != null,
                visualTransformation = PasswordVisualTransformation(),
                label = { Text("Confirmar contraseña") },
                placeholder = { Text("Ingrese su contraseña de nuevo.") },
                supportingText = { passwdConfirmationError?.let { Text(it) } }
            )

            errorMessage?.let {
                Text(text = it, color = androidx.compose.material3.MaterialTheme.colorScheme.error)
            }

            Button(onClick = onRegister, modifier = Modifier.fillMaxWidth())
            { Text("Registrarse") }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RegisterScreenViewPreview()
{
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var region by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwdConfirmation by remember { mutableStateOf("") }

    Surface(modifier = Modifier.fillMaxSize())
    {
        RegisterScreenContent(
            modifier = Modifier.fillMaxSize(),
            name = name,
            nameError = null,
            email = email,
            emailError = null,
            region = region,
            regionError = null,
            password = password,
            passwordError = null,
            passwdConfirmation = passwdConfirmation,
            passwdConfirmationError = null,
            errorMessage = null,
            onNameChange = { name = it },
            onEmailChange = { email = it },
            onRegionChange = { region = it },
            onPasswordChange = { password = it },
            onPasswdConfirmationChange = { passwdConfirmation = it },
            onRegister = {},
            onGoBack = {}
        )
    }
}