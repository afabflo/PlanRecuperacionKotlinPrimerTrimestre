package org.cbsoft.reto12

import java.time.LocalDate

class Viernes13 {
    fun VerificadorViernes(mes :Int? = null ,año:Int? = null){
    val mesSeguro = mes ?: LocalDate.now().monthValue
        val añoSeguro = año ?: LocalDate.now().year
        val fecha = LocalDate.of(añoSeguro ,mesSeguro,13)
        if(fecha.dayOfWeek.value == 5){
            print("Existe viernes 13 en el Mes de $mesSeguro año $añoSeguro")
        }
        else{
            print("No Existe viernes 13 en el Mes de $mesSeguro año $añoSeguro")
        }
    }
}