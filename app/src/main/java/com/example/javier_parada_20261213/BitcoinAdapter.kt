
package com.example.javier_parada_20261213

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.TextView
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

class BitcoinAdapter(
    private val context: Context,
    private val bitcoinList: List<BitcoinItem>,
    private val unidadMedida: String
) : BaseAdapter() {

    override fun getCount(): Int = bitcoinList.size

    override fun getItem(position: Int): BitcoinItem =
        bitcoinList[position]

    override fun getItemId(position: Int): Long =
        position.toLong()

    override fun getView(
        position: Int,
        convertView: View?,
        parent: ViewGroup
    ): View {

        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_bitcoin, parent, false)

        val textDate = view.findViewById<TextView>(
            R.id.textBitcoinDate
        )

        val textValue = view.findViewById<TextView>(
            R.id.textBitcoinValue
        )

        val bitcoinItem = getItem(position)

        textDate.text = formatDate(bitcoinItem.fecha)

        val numberFormat = NumberFormat.getNumberInstance(
            Locale("es", "CL")
        )

        numberFormat.maximumFractionDigits = 2

        textValue.text =
            "Valor: ${numberFormat.format(bitcoinItem.valor)} $unidadMedida"

        return view
    }

    private fun formatDate(dateString: String): String {

        return try {

            val inputFormat = SimpleDateFormat(
                "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'",
                Locale.getDefault()
            ).apply {
                timeZone = TimeZone.getTimeZone("UTC")
            }

            val outputFormat = SimpleDateFormat(
                "dd/MM/yyyy",
                Locale.getDefault()
            )

            val date: Date = inputFormat.parse(dateString)
                ?: return dateString

            outputFormat.format(date)

        } catch (e: Exception) {
            dateString
        }
    }
}
