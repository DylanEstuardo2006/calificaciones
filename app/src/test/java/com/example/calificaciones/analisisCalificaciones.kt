package com.example.calificaciones

fun main()
{
    val objeto = analizadorCalificaciones();
    objeto.agregarCalificacion();
    objeto.calcularPromedio();
    objeto.contarAprobadas();
    objeto.contarReprobadas();
    objeto.obtenerCalificacionMaxima();
    objeto.obtenerCalificacionMinima();

}