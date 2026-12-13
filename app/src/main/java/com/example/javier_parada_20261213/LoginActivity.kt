
package com.example.javier_parada_20261213

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    companion object {
        const val PREFS_NAME = "MyWalletPrefs"
        const val KEY_USERNAME = "username"
        const val KEY_LOGGED_IN = "logged_in"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val preferences = getSharedPreferences(
            PREFS_NAME,
            MODE_PRIVATE
        )

        // Si ya existe una sesión, ingresar directamente.
        if (preferences.getBoolean(KEY_LOGGED_IN, false)) {
            openMainActivity()
            return
        }

        val editUsername = findViewById<EditText>(R.id.editUsername)
        val editPassword = findViewById<EditText>(R.id.editPassword)
        val buttonLogin = findViewById<Button>(R.id.buttonLogin)

        buttonLogin.setOnClickListener {

            val username = editUsername.text.toString().trim()
            val password = editPassword.text.toString()

            if (username.isEmpty()) {
                editUsername.error = "Ingresa tu usuario"
                editUsername.requestFocus()
                return@setOnClickListener
            }

            if (password.isEmpty()) {
                editPassword.error = "Ingresa tu contraseña"
                editPassword.requestFocus()
                return@setOnClickListener
            }

            // Guardar el usuario y el estado de la sesión.
            preferences.edit()
                .putString(KEY_USERNAME, username)
                .putBoolean(KEY_LOGGED_IN, true)
                .apply()

            Toast.makeText(
                this,
                "Inicio de sesión correcto",
                Toast.LENGTH_SHORT
            ).show()

            openMainActivity()
        }
    }

    private fun openMainActivity() {
        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
        finish()
    }
}
