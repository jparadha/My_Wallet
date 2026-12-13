
package com.example.javier_parada_20261213

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity

class SplashActivity : AppCompatActivity() {

    private val splashDuration = 2000L

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        window.statusBarColor = getColor(R.color.wallet_navy)
        window.navigationBarColor = getColor(R.color.wallet_navy)

        Handler(Looper.getMainLooper()).postDelayed({

            val preferences = getSharedPreferences(
                LoginActivity.PREFS_NAME,
                MODE_PRIVATE
            )

            val isLoggedIn = preferences.getBoolean(
                LoginActivity.KEY_LOGGED_IN,
                false
            )

            val destination = if (isLoggedIn) {
                MainActivity::class.java
            } else {
                LoginActivity::class.java
            }

            startActivity(Intent(this, destination))
            finish()

        }, splashDuration)
    }
}
