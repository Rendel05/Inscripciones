package com.example.inscripcion.Vista

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.inscripcion.R

class ResultadoActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_resultado)

        val txtResultado: TextView = findViewById(R.id.txtResultado)

        val matricula: String? = intent.getStringExtra("matricula")
        val nombre: String? = intent.getStringExtra("nombre")
        val carrera: String? = intent.getStringExtra("carrera")
        val promedio: Double = intent.getDoubleExtra("promedio", 0.0)
        val total: Double = intent.getDoubleExtra("total", 0.0)

        txtResultado.text = """
            Matrícula: $matricula
            Nombre: $nombre
            Inscrito a: $carrera
            Promedio: $promedio
            Total a pagar: $${"%.2f".format(total)}
        """.trimIndent()

        val btnRegresar = findViewById<Button>(R.id.btnRegresar)
        btnRegresar.setOnClickListener {
            finish()
        }
    }
}
