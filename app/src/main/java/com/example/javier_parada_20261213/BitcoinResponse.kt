
package com.example.javier_parada_20261213

data class BitcoinResponse(
    val codigo: String,
    val nombre: String,
    val unidadMedida: String,
    val serie: List<BitcoinItem>
)

data class BitcoinItem(
    val fecha: String,
    val valor: Double
)
