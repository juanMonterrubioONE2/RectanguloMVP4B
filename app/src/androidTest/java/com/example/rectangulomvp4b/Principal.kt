package com.example.rectangulomvp4b

import com.example.rectangulomvp4b.Contrato.RectanguloContrat
import com.example.rectangulomvp4b.Presentador.RectanguloPresenter
import com.example.rectangulomvp4b.Vista.RectanguloView

    fun main(){
        var objeto  = RectanguloView()
        var presentador = RectanguloPresenter(objeto)
        objeto.setPresenter(presentador)
        println("=== Cálculo de Rectángulo ===")
        objeto.inicio()

}