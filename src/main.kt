fun main() {
    // 1.- Crear lista conceptos vacía
    val conceptos = mutableListOf<String>()

    // 2.- Crear lista categorias vacía
    val categorias = mutableListOf<String>()

    // 3.- Crear lista montos vacía
    val montos = mutableListOf<Double>()

    // 4 y 5.- Llamar a registrarGasto y verificar si se desea agregar otro registro
    do {
        registrarGasto(conceptos, categorias, montos)

        print("¿Desea agregar otro registro? (S/N): ")
        val respuesta = readln().trim().lowercase()
        println()
    } while (respuesta == "s" || respuesta == "si")

    // 6.- Llamar a mostrarGastos
    mostrarGastos(conceptos, categorias, montos)
}


fun registrarGasto(
    conceptos: MutableList<String>,
    categorias: MutableList<String>,
    montos: MutableList<Double>
) {
    println("REGISTRO DE GASTO")

    // 4.1.- Ingresar concepto
    print("Ingrese el concepto: ")
    val concepto = readln()

    // 4.2.- Ingresar categorías
    println("\nCategorías disponibles:")
    println("1. Alimentos")
    println("2. Transporte")
    println("3. Materiales")
    println("4. Otros")

    var opcionCategoria: Int

    do {
        print("Seleccione una categoría: ")
        opcionCategoria = readln().toIntOrNull() ?: 0

        if (opcionCategoria !in 1..4) {
            println("Categoría inválida. Intente nuevamente.")
        }

    } while (opcionCategoria !in 1..4)

    val categoria = when (opcionCategoria) {
        1 -> "Alimentos"
        2 -> "Transporte"
        3 -> "Materiales"
        else -> "Otros"
    }

    // 4.3.- Ingresar monto
    var monto: Double

    do {
        print("Ingrese el monto: ")
        monto = readln().toDoubleOrNull() ?: 0.0

        if (monto <= 0) {
            println("El monto debe ser mayor que cero.")
        }

    } while (monto <= 0)

    conceptos.add(concepto)
    categorias.add(categoria)
    montos.add(monto)

    println("\nGasto registrado correctamente.")
}


fun mostrarGastos(
    conceptos: List<String>,
    categorias: List<String>,
    montos: List<Double>
) {
    println("GASTOS REGISTRADOS")
    println()

    for (i in conceptos.indices) {
        println(
            "${i + 1}. ${conceptos[i].padEnd(12)} | " +
                    "${categorias[i].padEnd(11)} | " +
                    "$${"%.2f".format(montos[i])}"
        )
    }
}