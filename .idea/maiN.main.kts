#!/usr/bin/env kotlin

fun main() {
    println("Gestor semanal de gastos")
}
fun registrarGasto(
    conceptos: MutableList<String>,
    categorias: MutableList<String>,
    montos: MutableList<Double>
) {
    // Solicitar concepto
    print("Ingrese el concepto del gasto: ")
    val concepto = readln()

    // Categorías disponibles
    val categoriasDisponibles = listOf(
        "Alimentación",
        "Transporte",
        "Entretenimiento",
        "Salud",
        "Otros"
    )

    println("\nCategorías disponibles:")
    for (i in categoriasDisponibles.indices) {
        println("${i + 1}. ${categoriasDisponibles[i]}")
    }

    // Validar categoría
    var opcion: Int
    while (true) {
        print("Seleccione una categoría (1-${categoriasDisponibles.size}): ")
        opcion = readln().toIntOrNull() ?: -1

        if (opcion in 1..categoriasDisponibles.size) {
            break
        } else {
            println("Opción inválida. Intente nuevamente.")
        }
    }

    // Solicitar y validar monto
    var monto: Double
    while (true) {
        print("Ingrese el monto: ")
        monto = readln().toDoubleOrNull() ?: -1.0

        if (monto > 0) {
            break
        } else {
            println("El monto debe ser mayor que cero.")
        }
    }

    // Agregar datos a las listas
    conceptos.add(concepto)
    categorias.add(categoriasDisponibles[opcion - 1])
    montos.add(monto)

    println("\nGasto registrado correctamente.")
}
