package org.example

import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.joinAll
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import java.util.Scanner

fun main(){
Ej6()
}
fun Ej6(){

    runBlocking{
       val job= launch {
            var notificaiones: Int = 0
            while (isActive){
                println("tienes $notificaiones notificaciones")
                notificaiones++
                println("quieres salir?")
                val resp= readLine()
                if (resp.equals("si")){
                   cancel()
                }
                delay(250)
            }



        }
        job.join()
        println("has salido de la corutina")
    }

}