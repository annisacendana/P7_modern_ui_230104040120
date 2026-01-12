package id.antasari.p7_modern_ui_230104040120.auth

import android.content.Context

data class UserAccount(val name: String, val email: String, val password: String)

class AccountStorage(context: Context) {
    private val prefs = context.getSharedPreferences("secureauth_prefs", Context.MODE_PRIVATE)

    fun saveAccount(name: String, email: String, password: String) {
        prefs.edit()
            .putString("name", name)
            .putString("email", email)
            .putString("password", password)
            .putBoolean("hasAccount", true)
            .apply()
    }

    fun loadAccount(): UserAccount? {
        val has = prefs.getBoolean("hasAccount", false)
        if (!has) return null
        val name = prefs.getString("name", null) ?: return null
        val email = prefs.getString("email", null) ?: return null
        val pass = prefs.getString("password", null) ?: return null
        return UserAccount(name, email, pass)
    }

    fun clearAccount() {
        prefs.edit().clear().apply()
    }
}
