package com.example.inscripcion.Vista

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.inscripcion.Contrato.ContratoInscripcion
import com.example.inscripcion.Presentador.PresentadorInscripcion
import com.example.inscripcion.R

class MenuBecaActivity : AppCompatActivity(), ContratoInscripcion.Vista {

    private lateinit var presentador: ContratoInscripcion.Presentador
    private lateinit var edtMatricula: EditText
    private lateinit var edtNombre: EditText
    private lateinit var spnCarrera: Spinner
    private lateinit var edtPromedio: EditText
    private lateinit var btnContinuar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu_beca)

        edtMatricula = findViewById(R.id.edtMatricula)
        edtNombre = findViewById(R.id.edtNombre)
        spnCarrera = findViewById(R.id.spnCarrera)
        edtPromedio = findViewById(R.id.edtPromedio)
        btnContinuar = findViewById(R.id.btnContinuar)

        presentador = PresentadorInscripcion(this)


        val carreras = arrayOf(
            "Negocios y Mercadotecnia",
            "Ingeniería Mecánica",
            "Gastronomía",
            "Administración",
            "Contabilidad",
            "Ingeniería en Tecnologías de la Información e Innovación Digital",
            "Ingeniería Civil",
            "Ingeniería en Agrobiotecnología",
            "Ingeniería en Alimentos",
            "Ingeniería Mecatrónica"
        )

        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, carreras)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spnCarrera.adapter = adapter

        btnContinuar.setOnClickListener {
            val matricula = edtMatricula.text.toString().trim()
            val nombre = edtNombre.text.toString().trim()
            val promedioTexto = edtPromedio.text.toString().trim()


            if (matricula.isBlank()) {
                mostrarError("Por favor ingresa la matrícula.")
                return@setOnClickListener
            }

            if (nombre.isBlank()) {
                mostrarError("Por favor ingresa el nombre.")
                return@setOnClickListener
            }

            if (promedioTexto.isBlank()) {
                mostrarError("Por favor ingresa el promedio.")
                return@setOnClickListener
            }


            val promedio = promedioTexto.toDoubleOrNull()
            if (promedio == null) {
                mostrarError("El promedio debe ser un número.")
                return@setOnClickListener
            }

            presentador.calcularBeca(promedio)
        }

    }

    override fun mostrarBeca(beca: Double) {
        Toast.makeText(this, "Cálculo exitoso", Toast.LENGTH_SHORT).show()

        val intent = Intent(this, ResultadoActivity::class.java)
        intent.putExtra("matricula", edtMatricula.text.toString())
        intent.putExtra("nombre", edtNombre.text.toString())
        intent.putExtra("carrera", spnCarrera.selectedItem.toString())
        intent.putExtra("promedio", edtPromedio.text.toString().toDouble())
        intent.putExtra("total", beca)
        startActivity(intent)
    }

    override fun mostrarError(error: String) {
        Toast.makeText(this, error, Toast.LENGTH_SHORT).show()
    }
}
