package dev.alejo.ksafekmp.example

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun ExampleRoot(
    viewModel: ExampleViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {
//            TextField(
//                value = state.email,
//                onValueChange = { viewModel.updateEmail(it) },
//            )
//
//            TextField(
//                value = state.fullName,
//                onValueChange = { viewModel.updateFullName(it) },
//            )
            
            Text("Email: ${state.email}")
            Text("Full name: ${state.fullName}")

            Text("Is logged in: ${state.isLoggedIn}")

            Button(
                onClick = viewModel::onLogin
            ) {
                Text("Login")
            }

            Button(
                onClick = viewModel::onLogout
            ) {
                Text("Logout")
            }
        }
    }
}