package com.example.rectangulomvp4b.Contrato

interface RectanguloContrat {

        interface RectanguloView {
            fun showArea(area: Float)
            fun showTipoRectangulo(tipo: String)
            fun showPerimetro(perimetro: Float)
            fun showError()
        }

        interface RectanguloModel {
            fun CalcularArea(base: Float, altura: Float): Float
            fun CalcularPerimetro(base: Float, altura: Float): Float
            fun CalcularTipoRectangulo(base: Float, altura: Float): String
            fun ValidarRectangulo(base: Float, altura: Float): Boolean
        }

        interface RectanguloPresenter {
            fun CalcularArea(base: Float, altura: Float)
            fun CalcularPerimetro(base: Float, altura: Float)
            fun CalcularTipoRectangulo(base: Float, altura: Float)
            fun ValidarRectangulo(base: Float, altura: Float)
        }
}