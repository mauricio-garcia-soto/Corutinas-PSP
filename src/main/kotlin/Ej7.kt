package org.example
import kotlinx.coroutines.*
import kotlinx.coroutines.sync.Semaphore
import kotlinx.coroutines.sync.withPermit

fun main(){
Ej7()
}
fun Ej7()  {
    runBlocking {
        val semaphore = Semaphore(5)
        val scope = CoroutineScope(Dispatchers.Default)

        repeat(3) { pedido ->
            scope.launch {
                semaphore.withPermit {
                    println("Procesando pedido ${pedido + 1}")
                    delay(500)
                    println("Pedido ${pedido + 1} terminado")
                }
            }
        }

        delay(2000)
        println("Todos los pedidos procesados")
    }


}