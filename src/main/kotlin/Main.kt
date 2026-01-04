package org.cbsoft

import org.cbsoft.analizador.AnalizadorTexto
import org.cbsoft.corrutinas.Cafeteria
import org.cbsoft.reto00.FIzzBuzz
import org.cbsoft.reto01.LenguajeHacker
import org.cbsoft.reto04.FibonacciPrimoPar
import org.cbsoft.reto06.Partida
import org.cbsoft.reto12.Viernes13
import org.cbsoft.reto31.Abaco
import org.cbsoft.reto48.Competicion

suspend fun main(){
val reto00 = FIzzBuzz()
    //reto00.fizzBuzz()
    val reto01 = LenguajeHacker()
    //reto01.hacker()
    val reto04 = FibonacciPrimoPar()
   // reto04.ComprobarNumero()
    val reto06 = Partida()
   // reto06.JugarPartida()
    val reto48 = Competicion()
   // reto48.ordenar()
    val reto12 = Viernes13()
   // reto12.VerificadorViernes(2,2026)
    var reto31 = Abaco()
   // reto31.leerAbaco()

    //ANALIZADOR DE TEXTO
    println("=== ANALIZADOR DE TEXTO ===")
    val analizador = AnalizadorTexto()
    val texto = "Famouz es el album mas conocido de Jahyco "
    println("Frecuencia: ${analizador.analizarFrecuenciaPalabras(texto)}")
    println("Multinivel: ${analizador.agruparPalabrasMultinivel(texto)}")
    println("Reverso: ${analizador.filtrarTransformarPalabras(texto, 5)}")

    println("\n" + "=".repeat(20) + "\n")

    // CAFETERIA (Corrutinas)
    val cafeteria = Cafeteria()

    println("CAFETERIA ABIERTA")
    // Prueba
    val pedido = listOf("Café Americano", "Capuchino", "Té Verde")
    cafeteria.iniciarPreparacion(pedido)

    // Prueba Individual
    kotlinx.coroutines.delay(6000) // Esperamos a que terminen las anteriores
    println("\nPREPARANDO BEBIDA INDIVIDUAL:")
    cafeteria.prepararBebida("Chocolate Caliente")

    println("CAFETERIA CERRADA")
}