package com.example.rectangulomvp4b.Presentador

import com.example.rectangulomvp4b.Contrato.RectanguloContrat
import com.example.rectangulomvp4b.Modelo.RectanguloModel

class RectanguloPresenter(private var view: RectanguloContrat.RectanguloView):
    RectanguloContrat.RectanguloPresenter {

        private var model: RectanguloContrat.RectanguloModel= RectanguloModel()
    override fun CalcularArea(base: Float, altura: Float) {
        if (model.ValidarRectangulo(base, altura)) {
            val area = model.CalcularArea(base, altura)
            view.showArea(area)
        } else {
            view.showError()
        }
    }

    override fun CalcularPerimetro(base: Float, altura: Float) {
        if (model.ValidarRectangulo(base, altura)) {
            val perimetro = model.CalcularPerimetro(base, altura)
            view.showPerimetro(perimetro)
        } else {
            view.showError()
        }
    }
    override fun CalcularTipoRectangulo(base: Float, altura: Float) {
        val tipo = model.CalcularTipoRectangulo(base, altura)
        if (tipo == "No válido") {
            view.showError()
        } else {
            view.showTipoRectangulo(tipo)
        }
    }

    override fun ValidarRectangulo(base: Float, altura: Float) {
        if (!model.ValidarRectangulo(base, altura)) {
            view.showError()
        }
    }
}