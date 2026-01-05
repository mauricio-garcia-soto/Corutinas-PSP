package org.example
import kotlin.system.*
import kotlinx.coroutines.*
fun main(){
    Ej1()
}
fun Ej1(){
    runBlocking{
        println("iniciando sesion")
        launch{
            cargarPerfil()
        }
        launch{
            cargarPreferencias()
        }
        println("sesion iniciada")
    }
}
suspend fun cargarPerfil(){
    delay(1000)
    println("datos del perfil cargados")
}
suspend fun cargarPreferencias(){
    delay(1000)
    println("prefernecias cargadas")
}