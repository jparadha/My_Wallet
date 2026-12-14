
package com.example.javier_parada_20261213

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val preferences = getSharedPreferences(
            LoginActivity.PREFS_NAME,
            MODE_PRIVATE
        )

        val username = preferences.getString(
            LoginActivity.KEY_USERNAME,
            ""
        ) ?: ""

        val textWelcome = findViewById<TextView>(R.id.textWelcome)
        val buttonLogout = findViewById<Button>(R.id.buttonLogout)

        textWelcome.text = "Bienvenido: $username"

        // Acceso a los indicadores Bitcoin
        val bitcoinCard = findViewById<android.view.View>(
            R.id.cardBitcoin
        )

        bitcoinCard.setOnClickListener {
            val intent = Intent(this, BitcoinActivity::class.java)
            startActivity(intent)
        }

        // Cerrar sesión
        buttonLogout.setOnClickListener {

            preferences.edit()
                .remove(LoginActivity.KEY_USERNAME)
                .putBoolean(LoginActivity.KEY_LOGGED_IN, false)
                .apply()

            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}
