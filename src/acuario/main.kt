package acuario

fun cosntruirAcuario() {
    val acuario1 = Aquario()
    acuario1.imprimirtamano()
    val acuario2 = Aquario(ancho = 25)
    acuario2.imprimirtamano()
    val acuario3 = Aquario(alto = 35, largo = 110)
    acuario3.imprimirtamano()
    val acuario4 = Aquario(ancho = 25, alto = 30, largo = 110)
    acuario4.imprimirtamano()
    val acuario5 = Aquario(numeroPeces = 29)
    acuario5.imprimirtamano()
    val acuario6 = Aquario(numeroPeces = 29)
    acuario6.imprimirtamano()
    acuario6.volumen = 70
    acuario6.imprimirtamano()
    val acuario7 = Aquario(largo = 25, ancho = 25, alto = 40)
    acuario7.imprimirtamano()
    val acuario8 = Aquario(ancho = 25, largo = 25, alto = 40)
    acuario8.imprimirtamano()
    val torre = TanqueTorre(diametro = 25, alto = 40)
    torre.imprimirtamano()
}
fun main() {
    cosntruirAcuario()
}