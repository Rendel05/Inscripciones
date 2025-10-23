package com.example.inscripcion.Presentador

import com.example.inscripcion.Contrato.ContratoInscripcion
import com.example.inscripcion.Modelo.ModeloInscripcion


class PresentadorInscripcion(private val vista: ContratoInscripcion.Vista): ContratoInscripcion.Presentador
{
    private val modelo: ContratoInscripcion.Modelo = ModeloInscripcion()

    override fun calcularBeca(promedio: Double)
    {
        if(modelo.validaPromedio(promedio))
        {
            val beca = modelo.calcularBeca(promedio)
            vista.mostrarBeca(beca)

        }
        else
        {
            vista.mostrarError("El promedio debe estar entre 0 y 10")
        }
    }

}