package org.cbsoft.reto06

import kotlin.random.Random

class Partida {
    fun JugarPartida(){
        var contadorJ1 = 0
        var contadorJ2 = 0
        var movimiento1 = Movimiento.NULO
        var movimiento2 = Movimiento.NULO
        while(contadorJ1 != 3  && contadorJ2 != 3){
            println("Jugador 1 decide que vas a sacar 1-PIEDRA\n,2-PAPEL\n,3-TIJERA\n,4-LAGARTO\n,5-SPOCK\n")
            var numero = readlnOrNull()?.toIntOrNull()
            if(numero != null && numero > 0 &&  numero  < 6){
                var ia = Random.nextInt(1,6)
                movimiento1 = when(numero){
                    1  -> Movimiento.PIEDRA
                    2 -> Movimiento.PAPEL
                    3-> Movimiento.TIJERA
                    4-> Movimiento.LAGARTO
                    5-> Movimiento.SPOCK
                    else -> Movimiento.NULO
                }
                movimiento2 = when(ia){
                    1  -> Movimiento.PIEDRA
                    2 -> Movimiento.PAPEL
                    3-> Movimiento.TIJERA
                    4-> Movimiento.LAGARTO
                    5-> Movimiento.SPOCK
                    else -> Movimiento.NULO
                }
                val jugada = GanaJ1(movimiento1,movimiento2)
                if(movimiento2 == movimiento1){
                    println("Empate")
                }
                else if(jugada){
                    println("GANA J1 Ronda")
                    contadorJ1++
                }
                else{
                    println("GANA J2 Ronda")
                    contadorJ2++
                }

            }
            if(contadorJ1 == 3){
                println("Jugador 1 GANA!")
            }
            else if(contadorJ2 == 3){
                println("Jugador 2 GANA!")
            }

        }

    }
    fun GanaJ1(movimiento1 : Movimiento,movimiento2 : Movimiento) : Boolean{
        return (movimiento1 == Movimiento.PIEDRA && (movimiento2 == Movimiento.TIJERA || movimiento2 == Movimiento.LAGARTO)) ||
        (movimiento1 == Movimiento.PAPEL && (movimiento2 == Movimiento.SPOCK || movimiento2 == Movimiento.TIJERA)) ||
        (movimiento1 == Movimiento.TIJERA && (movimiento2 == Movimiento.PAPEL || movimiento2 == Movimiento.LAGARTO)) ||
        (movimiento1 == Movimiento.LAGARTO && (movimiento2 == Movimiento.SPOCK || movimiento2 == Movimiento.PAPEL)) ||
        (movimiento1 == Movimiento.SPOCK && (movimiento2 == Movimiento.TIJERA || movimiento2 == Movimiento.PIEDRA))
    }
}