package acuario

open class Aquario(open var ancho: Int = 20, open var alto: Int = 40, open var largo: Int = 100) {
    open val forma = "rectangulo"
    open var agua: Double= 0.0
        get() = volumen * 0.9
    open var volumen: Int
        get() = ancho * alto * largo /1000
        set(valor) {
            alto = (valor * 1000) / (ancho * largo)
        }

    fun imprimirtamano() {
        println("Ancho: $ancho cm \n" +
                "Alto: $alto cm \n" +
                "Largo: $largo cm")
        println("Volumen: $volumen l \n" +
                "Agua: $agua l (${agua/volumen*100.0}% lleno) \n")
    }

    constructor(numeroPeces: Int): this() {
        val tanque = numeroPeces * 2000 * 1.1
        alto = (tanque / (largo * ancho)).toInt()
    }
}