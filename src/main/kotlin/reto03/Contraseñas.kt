package org.cbsoft.reto03

class Contraseñas {
    fun generarContraseña(
        longitud : Int = 8,
        conMayus: Boolean = true,
        conNumeros: Boolean = true,
        conSimbol: Boolean = true,
    ) : String {
        var caracteresPosibles = ('a'..'z').toList()
        if(conMayus) caracteresPosibles += ('A'..'Z')
        if(conNumeros) caracteresPosibles += ('0'..'9')
        if(conSimbol) caracteresPosibles += listOf('!','@','#','*','&','%')

        var password = ""
        for(i in 1..longitud){
            password += caracteresPosibles.random()
        }
      return password
    }
}