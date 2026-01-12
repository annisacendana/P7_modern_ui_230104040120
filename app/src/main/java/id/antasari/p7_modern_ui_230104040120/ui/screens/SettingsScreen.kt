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
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import id.antasari.p7_modern_ui_230104040120.auth.AuthViewModel
import id.antasari.p7_modern_ui_230104040120.ui.components.AppCard

@Composable
fun SettingsScreen(
    vm: AuthViewModel,
    onBack: () -> Unit
) {
    val state by vm.uiState.collectAsState()
    var showDeleteDialog by remember { mutableStateOf(false) }

    Surface(Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(
            Modifier.fillMaxSize().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            // Top: Back + Title
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onBack) {
                    Icon(Icons.Filled.ArrowBack, contentDescription = null)
                }
                Text("Settings", style = MaterialTheme.typography.headlineSmall)
            }

            // Settings Card
            AppCard {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {

                    ToggleRow(
                        icon = Icons.Filled.DarkMode,
                        title = "Dark Mode",
                        subtitle = "Tema gelap/terang (global)",
                        checked = state.darkMode,
                        onCheckedChange = { vm.toggleDarkMode() }
                    )

                    Divider()

                    ToggleRow(
                        icon = Icons.Filled.Lock,
                        title = "App Lock (Opsional)",
                        subtitle = "Kunci app saat kembali dari background",
                        checked = state.appLock,
                        onCheckedChange = { vm.toggleAppLock() }
                    )
                }
            }

            // Actions Card
            AppCard {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {

                    ActionRow(
                        icon = Icons.Filled.Logout,
                        title = "Logout",
                        subtitle = "Keluar dari akun sekarang",
                        onClick = { vm.logout() }
                    )

                    Divider()

                    ActionRow(
                        icon = Icons.Filled.Delete,
                        title = "Delete Account",
                        subtitle = "Hapus akun tersimpan (tidak bisa undo)",
                        onClick = { showDeleteDialog = true }
                    )
                }
            }

            Spacer(Modifier.height(4.dp))
        }
    }

    // Dialog konfirmasi delete
    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            title = { Text("Delete Account?") },
            text = { Text("Akun akan dihapus dari penyimpanan lokal. Lanjutkan?") },
            confirmButton = {
                TextButton(
                    onClick = {
                        vm.deleteAccount()
                        showDeleteDialog = false
                        onBack()
                    }
                ) { Text("Delete") }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteDialog = false }) { Text("Cancel") }
            }
        )
    }
}

@Composable
private fun ToggleRow(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = null)
        Column(Modifier.weight(1f).padding(start = 12.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium)
            Text(subtitle, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}

@Composable
private fun ActionRow(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = null)
        Column(Modifier.weight(1f).padding(start = 12.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium)
            Text(subtitle, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        TextButton(onClick = onClick) { Text("Open") }
    }
}
