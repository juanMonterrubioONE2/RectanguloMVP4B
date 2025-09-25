package com.example.rectangulomvp4b.Modelo

import com.example.rectangulomvp4b.Contrato.RectanguloContrat

class RectanguloModel: RectanguloContrat.RectanguloModel{

    override fun CalcularArea(base: Float, altura: Float): Float {
        return base * altura
    }

    override fun CalcularPerimetro(base: Float, altura: Float): Float {
        return 2 * (base + altura)

    }
    override fun CalcularTipoRectangulo(base: Float, altura: Float): String {
        return if (!ValidarRectangulo(base, altura)) {
            "No válido"
        } else if (base == altura) {
            "Cuadrado"
        } else {
            "Rectángulo"
        }
    }

    override fun ValidarRectangulo(base: Float, altura: Float): Boolean {
        return base > 0 && altura > 0
    }
}