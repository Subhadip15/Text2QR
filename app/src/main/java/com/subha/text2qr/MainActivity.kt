package com.subha.text2qr

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material3.*
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.subha.text2qr.auth.AuthState
import com.subha.text2qr.auth.AuthViewModel
import com.subha.text2qr.auth.LoginScreen
import com.subha.text2qr.qr.QRGeneratorScreen
import com.subha.text2qr.ui.theme.Text2QRTheme // Make sure this matches your generated theme package

class MainActivity : ComponentActivity() {

    // Instantiate the ViewModel securely tied to the Activity lifecycle
    private val authViewModel: AuthViewModel by viewModels()

    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            // Wraps your app in standard Material 3 colors and typography
            Text2QRTheme {
                // Observe the authentication state in real-time
                val authState by authViewModel.authState.collectAsState()

                when (authState) {
                    is AuthState.Success -> {
                        // User is logged in -> Show QR App
                        Scaffold(
                            topBar = {
                                // Inside your Scaffold topBar block:
                                CenterAlignedTopAppBar(
                                    title = { Text("Text2QR") },
                                    colors = TopAppBarDefaults.topAppBarColors( // <-- Changed from centerAlignedTopAppBarColors
                                        containerColor = MaterialTheme.colorScheme.primary,
                                        titleContentColor = MaterialTheme.colorScheme.onPrimary,
                                        actionIconContentColor = MaterialTheme.colorScheme.onPrimary
                                    ),
                                    actions = {
                                        IconButton(onClick = { authViewModel.logout() }) {
                                            Icon(
                                                imageVector = Icons.AutoMirrored.Filled.ExitToApp,
                                                contentDescription = "Logout"
                                            )
                                        }
                                    }
                                )
                            }
                        ) { innerPadding ->
                            Box(modifier = Modifier.padding(innerPadding)) {
                                QRGeneratorScreen()
                            }
                        }
                    }
                    else -> {
                        // User is NOT logged in (Idle, Loading, or Error) -> Show Login
                        LoginScreen(
                            viewModel = authViewModel,
                            onLoginSuccess = { /* State change automatically handles navigation */ }
                        )
                    }
                }
            }
        }
    }
}