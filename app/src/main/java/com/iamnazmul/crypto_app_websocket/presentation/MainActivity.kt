package com.iamnazmul.crypto_app_websocket.presentation

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.navigation.fragment.NavHostFragment
import com.iamnazmul.crypto_app_websocket.R
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        installSplashScreen()
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        addOnDestinationChangedListener()
    }

    private fun addOnDestinationChangedListener() {
        val navHostFragment =
            supportFragmentManager.findFragmentById(R.id.fragmentContainerView) as NavHostFragment
        val navController = navHostFragment.navController
        navController.addOnDestinationChangedListener { _, destination, _ ->
            applyWindowInsetsForDestination(destination.id)
        }
    }

    private fun applyWindowInsetsForDestination(destinationId: Int) {
        val windowInsetsController =
            WindowCompat.getInsetsController(window, findViewById(R.id.main))
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            when (destinationId) {
                R.id.splashFragment -> {
                    v.setPadding(systemBars.left, 0, systemBars.right, 0)
                }

                else -> {
                    v.setPadding(
                        systemBars.left,
                        systemBars.top,
                        systemBars.right,
                        systemBars.bottom
                    )
                }
            }
            windowInsetsController.isAppearanceLightStatusBars = false
            insets
        }
    }
}