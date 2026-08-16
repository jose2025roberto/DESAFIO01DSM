package com.example.desafiopractico.ui.promedio

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.desafiopractico.R
import kotlinx.android.synthetic.main.activity_promedio.*
import java.text.DecimalFormat
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat

class PromedioActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_promedio)

        btnCalcular.setOnClickListener {
            val nombre = edtNombre.text.toString()
            val notas = listOf(
                edtNota1.text.toString().toDoubleOrNull(),
                edtNota2.text.toString().toDoubleOrNull(),
                edtNota3.text.toString().toDoubleOrNull(),
                edtNota4.text.toString().toDoubleOrNull(),
                edtNota5.text.toString().toDoubleOrNull()
            )

            if (nombre.isEmpty() || notas.any { it == null }) {
                Toast.makeText(this, getString(R.string.error_campos), Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (notas.any { it!! < 0 || it > 10 }) {
                Toast.makeText(this, getString(R.string.error_notas), Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val pesos = listOf(0.15, 0.20, 0.20, 0.20, 0.25)
            val promedio = calcularPromedio(notas.map { it!! }, pesos)
            val df = DecimalFormat("#.##")
            val resultado = df.format(promedio)

            val estado = if (promedio >= 6.0) getString(R.string.aprobado) else getString(R.string.reprobado)
            txtResultado.text = "${getString(R.string.promedio)}: $resultado\n$estado"

            enviarNotificacion(nombre, resultado, estado)
        }
    }

    private fun calcularPromedio(notas: List<Double>, pesos: List<Double>): Double {
        var suma = 0.0
        for (i in notas.indices) {
            suma += notas[i] * pesos[i]
        }
        return suma
    }

    private fun enviarNotificacion(nombre: String, promedio: String, estado: String) {
        val channelId = "promedio_channel"
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(channelId, "Resultados", NotificationManager.IMPORTANCE_DEFAULT)
            val manager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            manager.createNotificationChannel(channel)
        }

        val builder = NotificationCompat.Builder(this, channelId)
            .setSmallIcon(R.drawable.ic_launcher_foreground)
            .setContentTitle(getString(R.string.resultado_notificacion))
            .setContentText("$nombre: $promedio - $estado")
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)

        with(NotificationManagerCompat.from(this)) {
            notify(1, builder.build())
        }
    }
}
