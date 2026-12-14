
package com.example.javier_parada_20261213

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ListView
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class BitcoinActivity : AppCompatActivity() {

    private lateinit var apiService: BitcoinApiService

    private lateinit var progressBitcoin: ProgressBar
    private lateinit var textBitcoinStatus: TextView
    private lateinit var listBitcoin: ListView
    private lateinit var buttonBack: Button
    private lateinit var textWelcome: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bitcoin)

        progressBitcoin = findViewById(R.id.progressBitcoin)
        textBitcoinStatus = findViewById(R.id.textBitcoinStatus)
        listBitcoin = findViewById(R.id.listBitcoin)
        buttonBack = findViewById(R.id.buttonBack)
        textWelcome = findViewById(R.id.textWelcome)

        // Recuperar el nombre del usuario desde SharedPreferences
        val preferences = getSharedPreferences(
            LoginActivity.PREFS_NAME,
            MODE_PRIVATE
        )

        val username = preferences.getString(
            LoginActivity.KEY_USERNAME,
            ""
        ) ?: ""

        textWelcome.text = "Bienvenido: $username"

        apiService = BitcoinApiService()

        buttonBack.setOnClickListener {
            finish()
        }

        loadBitcoinData()
    }

    private fun loadBitcoinData() {

        progressBitcoin.visibility = View.VISIBLE
        textBitcoinStatus.visibility = View.VISIBLE
        textBitcoinStatus.text = "Consultando indicadores Bitcoin..."
        listBitcoin.visibility = View.GONE

        apiService.fetchBitcoinData(
            object : BitcoinApiService.BitcoinCallback {

                override fun onSuccess(response: BitcoinResponse) {

                    progressBitcoin.visibility = View.GONE

                    if (response.serie.isEmpty()) {
                        textBitcoinStatus.text =
                            "No hay registros disponibles."
                        listBitcoin.visibility = View.GONE
                        return
                    }

                    textBitcoinStatus.text =
                        "${response.nombre} - ${response.serie.size} registros históricos"

                    listBitcoin.adapter = BitcoinAdapter(
                        this@BitcoinActivity,
                        response.serie,
                        response.unidadMedida
                    )

                    listBitcoin.visibility = View.VISIBLE
                }

                override fun onError(message: String) {

                    progressBitcoin.visibility = View.GONE
                    listBitcoin.visibility = View.GONE

                    textBitcoinStatus.text =
                        "No fue posible cargar los indicadores.\n$message"
                }
            }
        )
    }

    override fun onDestroy() {
        super.onDestroy()

        if (::apiService.isInitialized) {
            apiService.shutdown()
        }
    }
}
