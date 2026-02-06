package dev.alejo.ksafekmp.example

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun ExampleRoot(
    viewModel: ExampleViewModel = koinViewModel()
) {
    Scaffold(
        modifier = Modifier
            .fillMaxSize()
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            Button(
                onClick = viewModel::incrementCounter
            ) {
                Text("Counter: ${viewModel.counter}")
            }

            TextField(
                value = viewModel.userCredentials.email,
                onValueChange = { viewModel.updateEmail(it) },
            )

            TextField(
                value = viewModel.userCredentials.password,
                onValueChange = { viewModel.updatePassword(it) },
            )
        }
    }
}