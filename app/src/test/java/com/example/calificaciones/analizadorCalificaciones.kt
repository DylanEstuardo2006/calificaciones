package com.example.calificaciones

class analizadorCalificaciones {
    var calificaciones = mutableListOf<Float>();

    fun agregarCalificacion()
    {
        println("Captura las calificaciones....")

        for(i in 1..7 )
        {
            println("Captura la calificacion: ${i}");
            val x = readln().toFloat();
            calificaciones.add(x);
        }
    }
    fun calcularPromedio()
    {
        val total = calificaciones.sum() / 7;
        println("El promedio es: ${total}");
    }
    fun contarAprobadas()
    {
        val aprobados = calificaciones.count {it >= 7 };
        println("El número de calificaciones aprobadas es: ${aprobados} ");
    }
    fun contarReprobadas()
    {
        val reprobadas = calificaciones.count {it < 7 };
        println("El número de calificaciones reprobadas es: ${reprobadas} ");
    }
    fun obtenerCalificacionMaxima()
    {
        val maximoValor = calificaciones.maxOrNull();
        println("La calificación mas alta fue: ${maximoValor}");
    }
    fun obtenerCalificacionMinima()
    {
        val minimoValor = calificaciones.minOrNull();
        println("La calificación mas baja fue: ${minimoValor}");
    }
}