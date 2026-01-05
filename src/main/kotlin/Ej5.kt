package org.example
import kotlinx.coroutines.*
fun main(){
Ej5()
}
fun Ej5(){
    runBlocking {
        val archivo1 = launch {
            repeat(5) { i ->
                println("estado archivo 1 : ${(i + 1) * 20}%")
                delay(1000)
            }
        }
        val archivo2 = launch {
            repeat(5) { i ->
                println("estado archivo 2: ${(i + 1) * 20}%")
                delay(1000)
            }
        }

        archivo1.join()
        archivo2.join()
        println("descargas completadas")
}
}
