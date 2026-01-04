package org.cbsoft.analizador

class AnalizadorTexto {
    fun analizarFrecuenciaPalabras(texto: String): Map<String, Int> {
        return texto.split(" ")
            .filter { it.isNotEmpty() }
            .groupBy { it }
            .mapValues { it.value.size }
            .toList()
            .sortedByDescending { it.second }
            .toMap()
    }
    fun agruparPalabrasMultinivel(texto: String): Map<Int, Map<Char, List<String>>> {
        return texto.split(" ")
            .filter { it.isNotEmpty() }
            .groupBy { it.length }
            .mapValues { entrada ->
                entrada.value.groupBy { palabra -> palabra.first().lowercaseChar() }
            }
    }
    fun filtrarTransformarPalabras(texto: String, longitudMinima: Int): List<String> {
        return texto.split(" ")
            .filter { it.length >= longitudMinima }
            .map { it.reversed() }
    }
    fun ejercicio(){
        val analizador = AnalizadorTexto()
        val miTexto = "hola mundo hola kotlin lenguaje lenguaje lenguaje"

        println("Frecuencia: ${analizador.analizarFrecuenciaPalabras(miTexto)}")
        println("Multinivel: ${analizador.agruparPalabrasMultinivel(miTexto)}")
        println("Transformadas: ${analizador.filtrarTransformarPalabras(miTexto, 5)}")
    }
}