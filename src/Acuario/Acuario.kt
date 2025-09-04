package Acuario
import kotlin.math.PI

open class Acuario(open var largo: Int = 100, open var ancho: Int = 20, open var alto: Int = 40) {

    // Constructor secundario que recibe el número de peces
    constructor(numeroDePeces: Int) : this() {
        val volumenNecesario = numeroDePeces * 2000 * 1.1
        alto = (volumenNecesario / (largo * ancho)).toInt()
    }

    // Propiedad open con forma
    open val forma = "rectángulo"

    // Propiedad calculada con getter y setter personalizado
    open var volumen: Int
        get() = ancho * alto * largo / 1000
        set(valor) {
            alto = (valor * 1000) / (ancho * largo)
        }

    // Propiedad open para el agua
    open var agua: Double = 0.0
        get() = volumen * 0.9

    fun imprimirTamano() {
        println(forma)
        println("Ancho: $ancho cm " +
                "Largo: $largo cm " +
                "Alto: $alto cm ")
        println("Volumen: $volumen l Agua: $agua l (${agua/volumen*100.0}% lleno)")
    }

    init {
        println("inicializando acuario")
    }
}

// Subclase TanqueTorre
class TanqueTorre(override var alto: Int, var diametro: Int) :
    Acuario(alto = alto, ancho = diametro, largo = diametro) {

    override var volumen: Int
        // Volumen cilíndrico = π * r² * h
        get() = (PI * (diametro/2) * (diametro/2) * alto / 1000).toInt()
        set(valor) {
            alto = ((valor * 1000) / (PI * (diametro/2) * (diametro/2))).toInt()
        }

    override var agua: Double = 0.0
        get() = volumen * 0.8  // 80% de agua en lugar de 90%

    override val forma = "cilindro"
}