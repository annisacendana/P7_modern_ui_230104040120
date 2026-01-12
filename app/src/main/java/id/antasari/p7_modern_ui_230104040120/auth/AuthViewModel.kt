package id.antasari.p7_modern_ui_230104040120.auth

import android.app.Application
import android.util.Patterns
import androidx.lifecycle.AndroidViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

data class AuthUiState(
    val name: String = "",
    val email: String = "",
    val password: String = "",
    val error: String? = null,
    val hasAccount: Boolean = false,
    val signedIn: Boolean = false,

    // Settings
    val darkMode: Boolean = false,
    val appLock: Boolean = false,

    // AppLock logic
    val requireReauth: Boolean = false,
    val lastBackgroundTime: Long = 0L,
    val lastAuthTime: Long = 0L
)

class AuthViewModel(app: Application) : AndroidViewModel(app) {

    private val storage = AccountStorage(app.applicationContext)

    private val _uiState = MutableStateFlow(AuthUiState())
    val uiState: StateFlow<AuthUiState> = _uiState

    init {
        val acct = storage.loadAccount()
        _uiState.update { it.copy(hasAccount = acct != null) }
    }

    fun updateName(v: String) = _uiState.update { it.copy(name = v, error = null) }
    fun updateEmail(v: String) = _uiState.update { it.copy(email = v, error = null) }
    fun updatePassword(v: String) = _uiState.update { it.copy(password = v, error = null) }

    fun signIn() {
        val email = _uiState.value.email.trim()
        val pass = _uiState.value.password

        if (email.isBlank() || pass.isBlank()) {
            _uiState.update { it.copy(error = "Email dan password wajib diisi.") }
            return
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            _uiState.update { it.copy(error = "Format email tidak valid.") }
            return
        }

        val acct = storage.loadAccount()
        if (acct == null || email != acct.email || pass != acct.password) {
            _uiState.update { it.copy(error = "Email atau password salah.") }
            return
        }

        _uiState.update {
            it.copy(
                signedIn = true,
                error = null,
                name = acct.name,
                lastAuthTime = System.currentTimeMillis()
            )
        }
    }

    fun createAccount(): Boolean {
        val name = _uiState.value.name.trim()
        val email = _uiState.value.email.trim()
        val pass = _uiState.value.password

        if (name.isBlank() || email.isBlank() || pass.isBlank()) {
            _uiState.update { it.copy(error = "Nama, email, password wajib diisi.") }
            return false
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            _uiState.update { it.copy(error = "Format email tidak valid.") }
            return false
        }
        if (pass.length < 6) {
            _uiState.update { it.copy(error = "Password minimal 6 karakter.") }
            return false
        }

        storage.saveAccount(name, email, pass)
        _uiState.update { it.copy(hasAccount = true, error = null) }
        return true
    }

    fun logout() {
        _uiState.update { it.copy(signedIn = false, password = "", requireReauth = false, error = null) }
    }

    // ===== SETTINGS =====
    fun toggleDarkMode() = _uiState.update { it.copy(darkMode = !it.darkMode) }
    fun toggleAppLock() = _uiState.update { it.copy(appLock = !it.appLock) }

    // ===== APP LOCK =====
    fun markBackgrounded(time: Long) {
        _uiState.update { it.copy(lastBackgroundTime = time) }
    }

    fun checkReauthNeeded(now: Long, timeoutMs: Long = 10_000L) {
        val s = _uiState.value
        if (!s.signedIn || !s.appLock) return
        if (now - s.lastBackgroundTime >= timeoutMs) {
            _uiState.update { it.copy(requireReauth = true) }
        }
    }

    fun unlockSuccess() {
        _uiState.update {
            it.copy(
                requireReauth = false,
                lastAuthTime = System.currentTimeMillis(),
                error = null
            )
        }
    }

    // ✅ INI YANG BIKIN ERROR HILANG (deleteAccount)
    fun deleteAccount() {
        storage.clearAccount()
        _uiState.update {
            it.copy(
                hasAccount = false,
                signedIn = false,
                name = "",
                email = "",
                password = "",
                error = null,
                requireReauth = false,
                lastBackgroundTime = 0L,
                lastAuthTime = 0L
            )
        }
    }
}
