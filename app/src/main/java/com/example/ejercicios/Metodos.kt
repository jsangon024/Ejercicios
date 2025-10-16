package com.example.ejercicios

//9
fun listaNombres() {
    // Declarar una lista de nombres
    val nombres = listOf("Ana", "Luis", "María", "Carlos", "Sofía")

    // Recorrer la lista con un for
    for (nombre in nombres) {
        // Imprimir cada nombre en mayúsculas
        println(nombre.uppercase())
    }
}

//10
fun Dividir() {
    val a = 10
    val b = 0

    try {
        val resultado = a / b
        println("El resultado de la división es: $resultado")
    } catch (e: ArithmeticException) {
        println("Error: No se puede dividir por cero.")
    } finally {
        println("Operación finalizada.")
    }
}

//11
fun saludar(nombre: String): String {
    return "¡Hola, $nombre! ¡Bienvenido/a!"
}

//12
fun mostrarPerfil(nombre: String, edad: Int = 18, ciudad: String = "Desconocida") {
    println("Nombre: $nombre | Edad: $edad | Ciudad: $ciudad")
}

//13
fun sumar(vararg/*Permite numero variable de argumentos del mismo tipo*/ numeros: Int): Int {
    var suma = 0
    for (n in numeros) {
        suma += n
    }
    return suma
}
//14
fun String.primeraLetraMayuscula(): String {
    if (this.isEmpty()) return this
    return this[0].uppercaseChar() + this.substring(1)
}

//15
//16
// Declaramos la clase Numero
class Numero(val valor: Int) {

    // Función infix para sumar dos objetos Numero
    infix fun suma(otro: Numero): Numero {
        return Numero(this.valor + otro.valor)
    }
}