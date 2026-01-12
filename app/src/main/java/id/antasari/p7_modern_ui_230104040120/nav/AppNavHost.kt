package id.antasari.p7_modern_ui_230104040120.nav

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import id.antasari.p7_modern_ui_230104040120.auth.AuthViewModel
import id.antasari.p7_modern_ui_230104040120.ui.screens.CreateAccountScreen
import id.antasari.p7_modern_ui_230104040120.ui.screens.HomeScreen
import id.antasari.p7_modern_ui_230104040120.ui.screens.LoginScreen
import id.antasari.p7_modern_ui_230104040120.ui.screens.SettingsScreen
import id.antasari.p7_modern_ui_230104040120.ui.screens.LockScreen

@Composable
fun AppNavHost(vm: AuthViewModel) {

    val navController = rememberNavController()
    val state by vm.uiState.collectAsState()

    /* ===============================
       APP LOCK (MODUL OPSIONAL)
       =============================== */
    if (state.requireReauth && state.signedIn) {
        LockScreen(vm = vm)
        return
    }

    /* ===============================
       NAVIGATION HOST
       =============================== */
    NavHost(
        navController = navController,
        startDestination = Routes.LOGIN
    ) {

        /* ---------- LOGIN ---------- */
        composable(Routes.LOGIN) {
            LoginScreen(
                vm = vm,
                onCreateAccount = {
                    navController.navigate(Routes.REGISTER)
                },
                onSuccess = {
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.LOGIN) { inclusive = true }
                    }
                }
            )
        }

        /* ---------- REGISTER ---------- */
        composable(Routes.REGISTER) {
            CreateAccountScreen(
                vm = vm,
                onBack = { navController.popBackStack() }
            )
        }

        /* ---------- HOME ---------- */
        composable(Routes.HOME) {
            HomeScreen(
                vm = vm,
                onGoSettings = {
                    navController.navigate(Routes.SETTINGS)
                }
            )
        }

        /* ---------- SETTINGS ---------- */
        composable(Routes.SETTINGS) {
            SettingsScreen(
                vm = vm,
                onBack = { navController.popBackStack() }
            )
        }
    }

    /* ===============================
       AUTO LOGOUT → BALIK LOGIN
       =============================== */
    LaunchedEffect(state.signedIn) {
        if (!state.signedIn) {
            navController.navigate(Routes.LOGIN) {
                popUpTo(0) { inclusive = true }
            }
        }
    }
}
