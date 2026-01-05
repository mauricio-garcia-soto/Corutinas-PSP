package org.example

import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.system.measureTimeMillis

fun main(){
    Ej2()
}
fun Ej2() = runBlocking {
    println("Temporizador iniciado")

    launch {
        repeat(5) { i ->
            println("Segundos: ${i + 1}")
            delay(1000)
        }
        println("Temporizador terminado")
    }
}

