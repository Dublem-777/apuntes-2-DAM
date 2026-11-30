class Coche(
    marca: String = "Genérico",
    modelo: String = "Desconocido",
    añoFabricacion: Int = 2020,
    precioBase: Double = 10000.0,
    color: Color = Color.BLANCO,
    val numPuerta: Int = 4
) : Vehiculo(marca, modelo, añoFabricacion, precioBase,color) {

    override fun calcularPrecioFinal(): Double {
        var precio = super.calcularPrecioFinal()
        if (numPuerta == 2) {
            return precio + 200
        } else {
            return precio
        }
    }
}

