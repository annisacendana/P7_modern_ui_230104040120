package id.antasari.p7_modern_ui_230104040120

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.ViewModelProvider
import id.antasari.p7_modern_ui_230104040120.auth.AuthViewModel

class MainActivity : ComponentActivity() {

    private var lastBackgroundTime = 0L
    private lateinit var vm: AuthViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        vm = ViewModelProvider(this)[AuthViewModel::class.java]

        setContent {
            SecureAuthApp(vm)
        }
    }

    override fun onPause() {
        super.onPause()
        lastBackgroundTime = System.currentTimeMillis()
        vm.markBackgrounded(lastBackgroundTime)
    }

    override fun onStop() {
        super.onStop()
        lastBackgroundTime = System.currentTimeMillis()
        vm.markBackgrounded(lastBackgroundTime)
    }

    override fun onResume() {
        super.onResume()
        vm.checkReauthNeeded(System.currentTimeMillis())
    }
}
