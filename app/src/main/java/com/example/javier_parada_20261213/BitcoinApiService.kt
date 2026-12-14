
package com.example.javier_parada_20261213

import android.os.Handler
import android.os.Looper
import org.json.JSONObject
import java.io.IOException
import java.net.HttpURLConnection
import java.net.URL
import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors

class BitcoinApiService {

    private val executor: ExecutorService =
        Executors.newSingleThreadExecutor()

    private val mainHandler = Handler(Looper.getMainLooper())

    interface BitcoinCallback {
        fun onSuccess(response: BitcoinResponse)
        fun onError(message: String)
    }

    fun fetchBitcoinData(callback: BitcoinCallback) {

        executor.execute {

            var connection: HttpURLConnection? = null

            try {
                val url = URL("https://mindicador.cl/api/bitcoin")

                connection = url.openConnection() as HttpURLConnection

                connection.requestMethod = "GET"
                connection.connectTimeout = 15000
                connection.readTimeout = 15000
                connection.setRequestProperty(
                    "Accept",
                    "application/json"
                )

                val responseCode = connection.responseCode

                if (responseCode != HttpURLConnection.HTTP_OK) {
                    throw IOException(
                        "Error al consultar la API. Código: $responseCode"
                    )
                }

                val jsonText = connection.inputStream
                    .bufferedReader(Charsets.UTF_8)
                    .use { it.readText() }

                val jsonObject = JSONObject(jsonText)

                val codigo = jsonObject.getString("codigo")
                val nombre = jsonObject.getString("nombre")
                val unidadMedida =
                    jsonObject.getString("unidad_medida")

                val serieJson = jsonObject.getJSONArray("serie")

                val serie = mutableListOf<BitcoinItem>()

                for (i in 0 until serieJson.length()) {

                    val itemJson = serieJson.getJSONObject(i)

                    val fecha = itemJson.getString("fecha")
                    val valor = itemJson.getDouble("valor")

                    serie.add(
                        BitcoinItem(
                            fecha = fecha,
                            valor = valor
                        )
                    )
                }

                val response = BitcoinResponse(
                    codigo = codigo,
                    nombre = nombre,
                    unidadMedida = unidadMedida,
                    serie = serie
                )

                mainHandler.post {
                    callback.onSuccess(response)
                }

            } catch (e: Exception) {

                val errorMessage = e.message
                    ?: "No fue posible obtener los datos de Bitcoin."

                mainHandler.post {
                    callback.onError(errorMessage)
                }

            } finally {
                connection?.disconnect()
            }
        }
    }

    fun shutdown() {
        executor.shutdown()
    }
}
