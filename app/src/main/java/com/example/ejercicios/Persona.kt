package com.example.ejercicios

fun saludoGlobal() {
    println("¡Hola desde la función global!")
}
class Persona(val nombre: String, val edad: Int) {
    fun saludar() {
        println("Hola, soy $nombre y tengo $edad años.")
    }
}

fun main() {
    val persona = Persona("Ana", 25) // aquí sí usamos paréntesis porque hay parámetros
    persona.saludar()


}