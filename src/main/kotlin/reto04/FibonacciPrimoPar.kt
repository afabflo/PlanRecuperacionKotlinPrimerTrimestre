package org.cbsoft.reto04

class FibonacciPrimoPar {

    fun ComprobarNumero(){

      var numero = 0
        do{
        print("Introduce un numero")
            numero = readlnOrNull()?.toIntOrNull() ?: -1
        }while (numero < 0)
        if(numero % 2 == 0){
            println("$numero es Par")
        }
        if(esNumPrimo(numero)){
           println("$numero es Primo")
        }
        if(esFibonacci(numero)){
            println("$numero Fibonacci")
        }
    }
    fun esNumPrimo(numero: Int) : Boolean{
        if(numero < 2) return false
        for(i in 2 until numero){
            if(numero % i == 0){
                return false
            }
        }
        return  true
    }
    fun esFibonacci(numero: Int) : Boolean{
        if(numero == 0 ||numero == 1 ) return true
        var a = 0
        var b = 1
        while(b < numero){
            val siguente = a +b
            a = b
            b = siguente
        }
        return b == numero
    }
}