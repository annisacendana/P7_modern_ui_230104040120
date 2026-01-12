package id.antasari.p7_modern_ui_230104040120.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import id.antasari.p7_modern_ui_230104040120.auth.AuthViewModel
import id.antasari.p7_modern_ui_230104040120.ui.components.*

@Composable
fun CreateAccountScreen(
    vm: AuthViewModel,
    onBack: () -> Unit
) {
    val state = vm.uiState.collectAsState().value

    Surface(Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(
            modifier = Modifier.fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row {
                IconButton(onClick = onBack) {
                    Icon(Icons.Filled.ArrowBack, contentDescription = null)
                }
                Spacer(Modifier.width(8.dp))
                Text("Create account", style = MaterialTheme.typography.headlineSmall)
            }

            if (state.error != null) {
                AppCard { Text(state.error!!, color = MaterialTheme.colorScheme.error) }
            }

            AppCard {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    AppTextField(
                        value = state.name,
                        onValueChange = vm::updateName,
                        label = "Full name",
                        leadingIcon = Icons.Filled.Person
                    )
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
                        leadingIcon = Icons.Filled.Lock
                    )

                    Text(
                        "Password minimal 6 karakter.",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    PrimaryButton(text = "Create Account") {
                        val ok = vm.createAccount()
                        if (ok) onBack()
                    }
                }
            }
        }
    }
}
