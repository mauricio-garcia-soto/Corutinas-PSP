package org.example

import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

fun main(){
    Ej3()
}
fun Ej3(){
    runBlocking {
        println("llamando a la api")
        launch{
            llamadaApi()
        }
    }

}
suspend fun llamadaApi(){
    delay(1000)
    println("eres una persona maravillosa")
}