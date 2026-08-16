package com.example.desafiopractico.ui.salario

import android.content.Context
import android.os.Bundle
import android.os.Vibrator
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.desafiopractico.R
import kotlinx.android.synthetic.main.activity_salario.*

class SalarioActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_salario)

        btnCalcularSalario.setOnClickListener {
            val nombre = edtEmpleado.text.toString()
            val salarioBase = edtSalario.text.toString().toDoubleOrNull()

            if (nombre.isEmpty() || salarioBase == null || salarioBase <= 0) {
                edtSalario.error = getString(R.string.error_salario)
                vibrarDispositivo()
                Toast.makeText(this, getString(R.string.error_salario), Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val afp = salarioBase * 0.0725
            val isss = salarioBase * 0.03
            val renta = calcularRenta(salarioBase)
            val salarioNeto = salarioBase - afp - isss - renta

            txtResultado.text = """
                ${getString(R.string.empleado)}: $nombre
                ${getString(R.string.salario_bruto)}: $salarioBase
                AFP: $afp
                ISSS: $isss
                Renta: $renta
                ${getString(R.string.salario_neto)}: $salarioNeto
            """.trimIndent()

            txtResultado.setTextColor(resources.getColor(R.color.colorNeto))
        }
    }

    private fun calcularRenta(salario: Double): Double {
        return when {
            salario <= 472.00 -> 0.0
            salario <= 895.24 -> ((salario - 472.00) * 0.10) + 17.67
            salario <= 2038.10 -> ((salario - 895.24) * 0.20) + 60.00
            else -> ((salario - 2038.10) * 0.30) + 288.57
        }
    }

    private fun vibrarDispositivo() {
        val vibrator = getSystemService(Context.VIBRATOR_SERVICE) as Vibrator
        vibrator.vibrate(500)
    }
}
