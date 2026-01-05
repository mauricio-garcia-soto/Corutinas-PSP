package org.example

import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.runBlocking
import kotlin.system.measureTimeMillis

fun main(){
 Ej4()
}
fun Ej4(){
    val time = measureTimeMillis {
        runBlocking{
            val temperatura=async{medirTemperatura(10)}
            val humedad=async{medirHumedad(60)}
            val viento=async{medirViento(4)}
            val temperaturaFinal=  temperatura.await()
            val humedadFinal=  humedad.await()
            val vientoFinal=viento.await()
            println("la temperatura es de $temperaturaFinal \n la humedad es de $humedadFinal  \n la viento velocidad del viento es de $vientoFinal")
        }
    }

}
suspend fun medirTemperatura(numero:Int):Int{
    delay(1000)
    return numero*2
}
suspend fun medirHumedad(numero:Int): Double {
    delay(1000)
    return numero*0.5
}
suspend fun medirViento(numero:Int):Int{
    delay(1000)
    return numero*10
}