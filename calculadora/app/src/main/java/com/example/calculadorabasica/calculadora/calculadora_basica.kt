package com.example.calculadorabasica.calculadora

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.desafiopractico.R
import kotlinx.android.synthetic.main.activity_calculadora.*
import java.io.OutputStreamWriter
import kotlin.math.pow
import kotlin.math.sqrt

class CalculadoraActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_calculadora)

        btnSumar.setOnClickListener { operar("+") }
        btnRestar.setOnClickListener { operar("-") }
        btnMultiplicar.setOnClickListener { operar("*") }
        btnDividir.setOnClickListener { operar("/") }
        btnExponente.setOnClickListener { operar("^") }
        btnRaiz.setOnClickListener { operar("√") }
    }

    private fun operar(op: String) {
        val num1 = edtNum1.text.toString().toDoubleOrNull()
        val num2 = edtNum2.text.toString().toDoubleOrNull()

        if (num1 == null) {
            Toast.makeText(this, getString(R.string.error_num1), Toast.LENGTH_SHORT).show()
            return
        }

        var resultado: Double? = null

        when (op) {
            "+" -> resultado = num1 + (num2 ?: 0.0)
            "-" -> resultado = num1 - (num2 ?: 0.0)
            "*" -> resultado = num1 * (num2 ?: 0.0)
            "/" -> {
                if (num2 == 0.0) {
                    Toast.makeText(this, getString(R.string.error_division), Toast.LENGTH_SHORT).show()
                    return
                }
                resultado = num1 / num2!!
            }
            "^" -> {
                if (num2 == null) {
                    Toast.makeText(this, getString(R.string.error_num2), Toast.LENGTH_SHORT).show()
                    return
                }
                resultado = num1.pow(num2)
            }
            "√" -> {
                if (num1 < 0) {
                    Toast.makeText(this, getString(R.string.error_raiz), Toast.LENGTH_SHORT).show()
                    return
                }
                resultado = sqrt(num1)
            }
        }

        if (resultado != null) {
            txtResultado.text = "${getString(R.string.resultado)}: $resultado"
            guardarHistorial("$num1 $op ${num2 ?: ""} = $resultado")
        }
    }

    private fun guardarHistorial(operacion: String) {
        try {
            val writer = OutputStreamWriter(openFileOutput("historial.txt", MODE_APPEND))
            writer.write("$operacion\n")
            writer.close()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
