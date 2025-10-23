package com.example.inscripcion.Contrato

interface ContratoInscripcion
{
    interface Modelo{
        fun calcularBeca(promedio:Double): Double
        fun validaPromedio(promedio: Double): Boolean
    }

    interface Presentador{
        fun calcularBeca(promedio:Double)
    }

    interface Vista
    {
        fun mostrarBeca(beca: Double)
        fun mostrarError(error: String)
    }
}