package org.cbsoft.reto00

class FIzzBuzz {
    public fun fizzBuzz(){
       val rango = 1..100
        for(i in rango){
           if(i % 5 == 0 && i % 3 == 0) println("FizzBuzz")
           else if(i % 3 == 0) println("Fizz")
            else if(i % 5 == 0) println("Buzz")
            else println("$i")
        }
    }
}