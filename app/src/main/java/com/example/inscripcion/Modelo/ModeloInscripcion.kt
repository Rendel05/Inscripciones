package com.example.inscripcion.Modelo

import com.example.inscripcion.Contrato.ContratoInscripcion

class ModeloInscripcion : ContratoInscripcion.Modelo {

    companion object {
        private const val COLEGIATURA_BASE = 1500.0
    }

    override fun calcularBeca(promedio: Double): Double {
        val descuento: Double = when {
            promedio >= 9.5 -> 0.40
            promedio >= 8.3 -> 0.20
            else -> 0.0
        }

        val total: Double = COLEGIATURA_BASE * (1 - descuento)
        return total
    }

    override fun validaPromedio(promedio: Double): Boolean {
        return promedio in 0.0..10.0
    }
}
