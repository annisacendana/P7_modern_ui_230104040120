package id.antasari.p7_modern_ui_230104040120.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import id.antasari.p7_modern_ui_230104040120.auth.AuthViewModel
import id.antasari.p7_modern_ui_230104040120.ui.components.AppCard
import id.antasari.p7_modern_ui_230104040120.ui.components.AppTopBar
import id.antasari.p7_modern_ui_230104040120.ui.components.PrimaryButton

@Composable
fun HomeScreen(
    vm: AuthViewModel,
    onGoSettings: () -> Unit
) {
    val state by vm.uiState.collectAsState()

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column {

            /* ---------- TOP BAR ---------- */
            AppTopBar(title = "Home")

            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                /* ---------- USER INFO ---------- */
                AppCard {
                    Text(
                        text = "Welcome 👋",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        text = state.name.ifBlank { "User" },
                        style = MaterialTheme.typography.headlineSmall
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = "Email: ${state.email.ifBlank { "-" }}",
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                /* ---------- SECURITY STATUS (DINAMIS) ---------- */
                AppCard {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {

                        Text(
                            text = "Security Status",
                            style = MaterialTheme.typography.titleMedium
                        )

                        StatusRow(
                            label = "Dark Mode",
                            value = if (state.darkMode) "ON" else "OFF"
                        )

                        StatusRow(
                            label = "App Lock",
                            value = if (state.appLock) "ON" else "OFF"
                        )

                        StatusRow(
                            label = "Require Re-auth",
                            value = if (state.requireReauth) "YES" else "NO"
                        )

                        StatusRow(
                            label = "Last Background Time",
                            value = if (state.lastBackgroundTime == 0L)
                                "-" else state.lastBackgroundTime.toString()
                        )

                        StatusRow(
                            label = "Last Auth Time",
                            value = if (state.lastAuthTime == 0L)
                                "-" else state.lastAuthTime.toString()
                        )
                    }
                }

                /* ---------- ACTION BUTTONS ---------- */
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    PrimaryButton(
                        text = "Settings",
                        modifier = Modifier.weight(1f),
                        onClick = onGoSettings
                    )

                    OutlinedButton(
                        modifier = Modifier.weight(1f),
                        onClick = { vm.logout() }
                    ) {
                        Text("Logout")
                    }
                }

                /* ---------- QUICK SETTINGS LINK ---------- */
                TextButton(onClick = onGoSettings) {
                    androidx.compose.material3.Icon(
                        imageVector = Icons.Filled.Settings,
                        contentDescription = null
                    )
                    Spacer(Modifier.padding(start = 6.dp))
                    Text("Open Settings")
                }
            }
        }
    }
}

/* ---------- REUSABLE STATUS ROW ---------- */
@Composable
private fun StatusRow(
    label: String,
    value: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = value,
            style = MaterialTheme.typography.titleMedium
        )
    }
}
