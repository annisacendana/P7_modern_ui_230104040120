package id.antasari.p7_modern_ui_230104040120

import androidx.compose.runtime.*
import id.antasari.p7_modern_ui_230104040120.auth.AuthViewModel
import id.antasari.p7_modern_ui_230104040120.nav.AppNavHost
import id.antasari.p7_modern_ui_230104040120.ui.theme.P7ModernUiTheme

@Composable
fun SecureAuthApp(vm: AuthViewModel) {
    val state by vm.uiState.collectAsState()
    P7ModernUiTheme(darkTheme = state.darkMode) {
        AppNavHost(vm)
    }
}
