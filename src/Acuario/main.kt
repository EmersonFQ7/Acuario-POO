package Acuario

fun construirAcuario() {
    // Acuario rectangular
    println("=== Acuario rectangular 25x25x40 ===")
    val miAcuario = Acuario(ancho = 25, largo = 25, alto = 40)
    miAcuario.imprimirTamano()

    // Tanque torre cilíndrico
    println("\n=== Tanque Torre Cilíndrico ===")
    val miTorre = TanqueTorre(diametro = 25, alto = 40)
    miTorre.imprimirTamano()

    // También puedes mantener el código anterior si lo necesitas
    println("\n=== Acuario para 29 peces ===")
    val acuario7 = Acuario(numeroDePeces = 29)
    acuario7.imprimirTamano()
}

fun main() {
    construirAcuario()
}