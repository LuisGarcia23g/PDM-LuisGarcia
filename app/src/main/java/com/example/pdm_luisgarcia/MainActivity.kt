package com.example.pdm_luisgarcia

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val lab = ejerciciosLaboratorio()

        lab.probarCompu()
        lab.probarCalcu()
        lab.pasarLista()

        setContent {

        }
    }
}

class ejerciciosLaboratorio(){

    class Computadora(var sistemaOperativo: String,
                      var ram: Int,
                      var almacenamiento: Int,
                      var cpu: String){
        val encendida: Boolean = true
        var programas = mutableListOf<String>()

        fun encender(){
            if (encendida){
                println("Computadora encendiendo")
            }else{
                println("Computadora apagada")
            }
        }

        fun actualizarRam(nuevaRam:Int){
            ram = nuevaRam
            println("Ahora tienes $nuevaRam GB de RAM")
        }

        fun actualizarAlmacenamiento(nuevoAlmacenamiento:Int){
            almacenamiento = nuevoAlmacenamiento
            println("Ahora tienes $nuevoAlmacenamiento GB de almacenamiento")
        }

        fun actualizarSistema(nuevoSistema: String){
            sistemaOperativo = nuevoSistema
            println("Ahora usas $nuevoSistema")
        }

        fun actualizarCpu(nuevoCpu:String){
            cpu = nuevoCpu
            println("Ahora tienes procesador $nuevoCpu")
        }

        fun instalarPrograma(nombre: String) {
            programas.add(nombre)
            println("Instalado: $nombre")
        }

        fun obtenerProgramas(): MutableList<String> {
            val encontrados = mutableListOf<String>()
            val anio = "2026"

            for (programa in programas) {
                if (programa.contains(anio)) {
                    encontrados.add(programa)
                }
            }
            return encontrados
        }

        fun mostrarEspecificaciones() {
            println("Tu computadora tiene:")
            println("Procesador: $cpu")
            println("RAM: $ram GB")
            println("Almacenamiento: $almacenamiento GB")
            println("Sistema Operativo: $sistemaOperativo")
        }
    }

    class Calculadora(val marca: String,
                      val vidaUtil: Int,
                      val precio: Double){

        fun sumar(num1: Double, num2: Double): Double {
            return num1 + num2
        }

        fun restar(num1: Double, num2: Double): Double {
            return num1 - num2
        }

        fun multiplicar(num1: Double, num2: Double): Double {
            return num1 * num2
        }

        fun dividir(num1: Double, num2: Double): Double {
            if (num2 == 0.0) {
                println("No se puede dividir entre cero.")
                return 0.0
            } else {
                return num1 / num2
            }
        }

        fun mostrarInformacion() {
            println("Calculadora $marca")
            println("Vida útil: $vidaUtil años")
            println("Precio: $$precio")
        }
    }

    class Estudiante(
        val nombre: String,
        val carnet: Int,
        val materia: String
    ) {
        fun mostrarDatos(){
            println("Nombre: $nombre")
            println("Carnet: $carnet")
        }
    }

    fun buscarPorMateria(lista: List<Estudiante>, materiaBuscada: String) {
        println("Buscando estudiantes en: $materiaBuscada")
        var total = 0

        for (estudiante in lista) {
            if (estudiante.materia == materiaBuscada) {
                estudiante.mostrarDatos()
                total++
            }
        }
        println("Total encontrados: $total\n")
    }

    fun probarCompu(){
        val miPC = Computadora("Windows 11", 8, 256, "Ryzen 5")

        miPC.encender()
        miPC.mostrarEspecificaciones()
        miPC.actualizarRam(16)

        miPC.instalarPrograma("Word 2026")
        miPC.instalarPrograma("JuegoViejito 2015")
        miPC.instalarPrograma("Excel 2026")
        miPC.instalarPrograma("Explorer 1543")

        val resultado = miPC.obtenerProgramas()
        for (programa in resultado) {
            println("- $programa")
        }
    }

    fun probarCalcu(){
        val miCalculadora = Calculadora("Casio", 10, 15.99)
        miCalculadora.mostrarInformacion()

        val suma = miCalculadora.sumar(10.5, 5.0)
        println("Resultado suma: $suma")

        val multiplicacion = miCalculadora.multiplicar(3.0, 4.0)
        println("Resultado multiplicación: $multiplicacion")

        val division = miCalculadora.dividir(15.0, 3.0)
        println("Resultado división: $division")
    }

    fun pasarLista(){
        val est1 = Estudiante("Luis Garcia", 111124, "Electricidad y Magnetismo")
        val est2 = Estudiante("Jimmy Flores ", 124124, "Electricidad y Magnetismo")
        val est3 = Estudiante("Daniel Rosales", 131424, "Electricidad y Magnetismo")
        val est4 = Estudiante("Kevin Pacheco", 144124, "Calculo III")
        val est5 = Estudiante("Rodrigo Hernandez", 151124, "Calculo III")
        val est6 = Estudiante("Gordo Gordinez", 161124, "Calculo III")
        val est7 = Estudiante("Bryan Kikuchi", 174124, "Calculo III")

        val ciclo = listOf(est1, est2, est3, est4, est5, est6, est7)

        buscarPorMateria(ciclo, "Electricidad y Magnetismo")
    }
}