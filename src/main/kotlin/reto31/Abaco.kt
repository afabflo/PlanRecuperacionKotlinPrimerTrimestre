package org.cbsoft.reto31

class Abaco {
    fun leerAbaco(){
        val abaco = arrayOf(
            "O---OOOOOOOO",
            "OOO---OOOOOOO",
            "---OOOOOOOOOO",
            "OOOOOOO---OOO",
            "OOOOOOOOOO---",
            "OO---OOOOOOOO",
            "OOOOO---OOOOO"
        )
    var digitos = abaco.map { fila -> fila.split("---")[0].length }
        var numeroFinal = digitos.joinToString("")
        println("El numero representado final es $numeroFinal")
    }
}