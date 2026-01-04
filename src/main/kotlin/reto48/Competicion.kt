package org.cbsoft.reto48

class Competicion {
    var lista = listOf<Jugador>(
        Jugador("Ana",222),
        Jugador("David",236),
        Jugador("Lopez",234),
        Jugador("Maria",180),
        Jugador("Pedro",240),
        Jugador("Aitor",180),
        Jugador("Renoo",240),
        Jugador("Gabo",240),

    )

    fun ordenar(){
        var num = 1
        var listaOrdenada = lista.sortedByDescending { it.puntos}
        println("-RANKING Jugadores-")
        for( i in listaOrdenada){
            println("Jugador $num $i")
            num++
        }
    }
}