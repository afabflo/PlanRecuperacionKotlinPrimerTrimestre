package org.cbsoft.reto01

class LenguajeHacker {
    fun hacker(){
        val mapaHacker = mapOf(
            "A" to "4",
            "B" to "L3",
            "C" to "[",
            "D" to ")",
            "E" to "3",
            "F" to "F",
            "G" to "&",
            "H" to "#",
            "I" to "1",
            "J" to ",_",
            "K" to "|<",
            "L" to "1",
            "M" to "//",
            "N" to "^/",
            "O" to "0",
            "P" to "|*",
            "Q" to "(_,)",
            "R" to "I2",
            "S" to "5",
            "T" to "7",
            "U" to "(_)",
            "V" to "\\/",
            "W" to "\\/\\/",
            "X" to "><",
            "Y" to "j",
            "Z" to "2",
            "1" to "L",
            "0" to "o"
        )
        print("Introduce una frase para convertir al lenguaje hacker")
        val frase = readlnOrNull()
        var fraseTraducida = ""
        if(frase != null && frase != ""){
            val fraseStr = frase.uppercase()
            for(i in fraseStr){
                val letraStr = i.toString()
                val traduccion = mapaHacker.getOrDefault(letraStr,letraStr)
                fraseTraducida += traduccion;
            }
        }
    print("La frase es $fraseTraducida")
    }


}