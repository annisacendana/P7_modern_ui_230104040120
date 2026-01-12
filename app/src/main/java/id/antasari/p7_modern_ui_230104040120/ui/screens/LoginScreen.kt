package id.antasari.p7_modern_ui_230104040120.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Fingerprint
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import id.antasari.p7_modern_ui_230104040120.auth.AuthViewModel
import id.antasari.p7_modern_ui_230104040120.ui.components.*

@Composable
fun LoginScreen(
    vm: AuthViewModel,
    onCreateAccount: () -> Unit,
    onSuccess: () -> Unit
) {
    val state = vm.uiState.collectAsState().value
    var passwordVisible by remember { mutableStateOf(false) }

    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Spacer(Modifier.height(8.dp))

            // Header
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    imageVector = Icons.Filled.Fingerprint,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(56.dp)
                )
                Spacer(Modifier.height(8.dp))
                Text("SecureAuth", style = MaterialTheme.typography.displaySmall)
                Text(
                    "Sign in to continue",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // Error card
            if (state.error != null) {
                AppCard {
                    Text(
                        text = state.error,
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }

            // Form Card
            AppCard {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    AppTextField(
                        value = state.email,
                        onValueChange = vm::updateEmail,
                        label = "Email address",
                        leadingIcon = Icons.Filled.Email
                    )

                    AppTextField(
                        value = state.password,
                        onValueChange = vm::updatePassword,
                        label = "Password",
                        leadingIcon = Icons.Filled.Lock,
                        trailingIcon = {
                            IconButton(onClick = { passwordVisible = !passwordVisible }) {
                                Icon(
                                    imageVector = if (passwordVisible) Icons.Filled.VisibilityOff else Icons.Filled.Visibility,
                                    contentDescription = null
                                )
                            }
                        },
                        visualTransformation =
                            if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation()
                    )

                    PrimaryButton(text = "Sign In") {
                        vm.signIn()
                        if (vm.uiState.value.signedIn) onSuccess()
                    }

                    Divider()

                    // Fingerprint button (UI only untuk langkah ini)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center
                    ) {
                        IconButton(onClick = { /* nanti isi biometric di langkah 8 */ }) {
                            Icon(Icons.Filled.Fingerprint, contentDescription = null)
                        }
                    }

                    SecondaryOutlineButton(text = "Create Account") {
                        onCreateAccount()
                    }
                }
            }

            // Info card
            AppCard {
                Text("Secure & Private", style = MaterialTheme.typography.titleMedium)
                Text(
                    "Akun disimpan lokal untuk praktikum ini.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
