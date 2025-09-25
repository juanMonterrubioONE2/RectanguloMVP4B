package com.example.rectangulomvp4b.Vista

import com.example.rectangulomvp4b.Contrato.RectanguloContrat
import com.example.rectangulomvp4b.Presentador.RectanguloPresenter

class RectanguloView: RectanguloContrat.RectanguloView {

    private lateinit var presenter : RectanguloContrat.RectanguloPresenter

    fun setPresenter(presenter: RectanguloContrat.RectanguloPresenter){
        this.presenter = presenter
    }

    fun inicio() {

        println("---Calculadora de rectangulo----")
        println("Ingrese la base del rectángulo:")
        val base = readln().toFloat()

        println("Ingrese la altura del rectángulo:")
        val altura = readln().toFloat()

        println("Menu de opciones")
        println("[1]-Calcular area...")
        println("[2]-Calcular perimetro...")
        println("[3]-Calcular tipo de rectangulo...")
        println("[4]-Salir...")
        val op: String=readln().toString()

        when(op){
            "1" -> presenter.CalcularArea(base = base, altura = altura)
            "2" -> presenter.CalcularPerimetro(base = base, altura = altura)
            "3" -> presenter.CalcularTipoRectangulo(base = base, altura = altura)
            "4" -> return

        }
    }

    override fun showArea(area: Float) {
        println("El área del rectángulo es: ${area}")
    }

    override fun showPerimetro(perimetro: Float) {
        println("El perímetro del rectángulo es: ${perimetro}")
    }
    override fun showTipoRectangulo(tipo: String) {
        println("El tipo de rectángulo es: ${tipo}")
    }

    override fun showError() {
        TODO("Not yet implemented")
    }
}