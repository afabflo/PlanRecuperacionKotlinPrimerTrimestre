package org.cbsoft.corrutinas

import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class Cafeteria {
    private val tiempos = mapOf(
        "Café Americano" to 2000L,
        "Té Verde" to 3000L,
        "Capuchino" to 4000L,
        "Chocolate Caliente" to 5000L
    )

    suspend fun iniciarPreparacion(pedidos: List<String>) = coroutineScope {
        pedidos.forEach { nombre ->
            launch {
                prepararBebida(nombre)
            }
        }
    }
    suspend fun prepararBebida(nombre: String) {
        val msTotal = tiempos[nombre] ?: 2000L
        println("Iniciando -> $nombre (${msTotal / 1000} segundos)")

        (0..4).forEach { i ->
            val porcentaje = i * 25
            println("$nombre - $porcentaje%")
            if (i < 4) delay(msTotal / 4)
        }
        println("$nombre - Listo")
    }
}