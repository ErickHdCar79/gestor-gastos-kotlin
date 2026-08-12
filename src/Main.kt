


/*
1. Alimentos.
2. Transporte.
3. Materiales escolares.
4. Entretenimiento.
5. Otros.
 */





// Listas no mutables para trabajar de mientras
val Conceptos = listOf("Cafe", "Atole", "Pluma", "QroBus", "Uber", "Lapiz", "Goma", "Netflix", "AmazonPrime")
val Categorias = listOf("Alimentos", "Alimentos", "Materiales escolares", "Transporte", "Transporte", "Materiales escolares", "Materiales escolares", "Entretenimiento", "Entretenimiento", )
val Montos = listOf(20.0,28.0,12.0,6.0,40.0,5.0,10.0,369.99,99.99)

fun main() {

    var Total = calcularTotal(Montos)
    var Mayor = obtenerPosicionGastoMayor(Montos)
    println("Total = $Total")
    println("Total = $Mayor")
}

fun calcularTotal(montos: List<Double>): Double{
    var Suma = 0.0
    for (i in Montos.size - 1 downTo 0) {
        Suma += Montos[i]
    }
    return Suma
}

fun obtenerPosicionGastoMayor(montos: List<Double>): Int{
    var Mayor = 0
    for (i in Montos.size - 1 downTo 0) {
        if(Montos[i] > Mayor){
            Mayor = montos.indexOf(montos[i])
        }
    }
    return Mayor
}

fun calcularTotalPorCategoria(Categorias: List<String>, Montos: List<Double>, categoriaBuscada: String): Double{

    var y = 1.0

    return y
}






/*



fun calcularTotal(montos: List<Double>): Double

fun obtenerPosicionGastoMayor(montos: List<Double>): Int

fun calcularTotalPorCategoria(
    categorias: List<String>,
    montos: List<Double>,
    categoriaBuscada: String
): Double



//      Las funciones deberán

//Utilizar ciclos para recorrer las listas.
//Considerar el caso en el que todavía no existan gastos.
//Evitar variables globales.
//Devolver resultados, no imprimirlos directamente.


// También deberá programar una función para mostrar los resultados:
fun mostrarResumen(
    conceptos: List<String>,
    categorias: List<String>,
    montos: List<Double>
)

*/