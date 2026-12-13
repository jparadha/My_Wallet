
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

        buttonLogout.setOnClickListener {

            // Eliminar los datos de la sesión.
            preferences.edit()
                .remove(LoginActivity.KEY_USERNAME)
                .putBoolean(LoginActivity.KEY_LOGGED_IN, false)
                .apply()

            // Regresar al login.
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}
