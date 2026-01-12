package id.antasari.p7_modern_ui_230104040120.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Fingerprint
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import id.antasari.p7_modern_ui_230104040120.auth.AuthViewModel
import id.antasari.p7_modern_ui_230104040120.ui.components.PrimaryButton

@Composable
fun LockScreen(vm: AuthViewModel) {
    Surface(Modifier.fillMaxSize()) {
        Column(
            Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(Icons.Filled.Lock, null, Modifier.size(64.dp))
            Text("App Locked", style = MaterialTheme.typography.headlineSmall)
            Spacer(Modifier.height(16.dp))

            IconButton(onClick = { vm.unlockSuccess() }) {
                Icon(Icons.Filled.Fingerprint, null)
            }

            PrimaryButton(text = "Unlock") {
                vm.unlockSuccess()
            }
        }
    }
}
