package id.antasari.p7_modern_ui_230104040120.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import id.antasari.p7_modern_ui_230104040120.auth.AuthViewModel
import id.antasari.p7_modern_ui_230104040120.ui.components.AppCard
import id.antasari.p7_modern_ui_230104040120.ui.components.AppTopBar

@Composable
fun SecurityDetailsScreen(vm: AuthViewModel) {
    val state by vm.uiState.collectAsState()

    Column {
        AppTopBar("Security Details")
        Column(Modifier.padding(16.dp)) {
            AppCard {
                Text("Dark Mode: ${state.darkMode}")
                Text("App Lock: ${state.appLock}")
                Text("Require Reauth: ${state.requireReauth}")
                Text("Last Background: ${state.lastBackgroundTime}")
                Text("Last Auth: ${state.lastAuthTime}")
            }
        }
    }
}
