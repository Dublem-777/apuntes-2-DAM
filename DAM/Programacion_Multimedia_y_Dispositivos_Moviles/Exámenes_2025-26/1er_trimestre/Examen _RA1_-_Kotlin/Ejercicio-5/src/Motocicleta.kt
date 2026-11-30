class Motocicleta(
    marca: String = "Genérico",
    modelo: String = "Desconocido",
    añoFabricacion: Int = 2020,
    precioBase: Double = 10000.0,
    color: Color = Color.BLANCO,
    val cilindradas: Int = 125,
    val esElectrica: Boolean = false
) : Vehiculo(marca, modelo, añoFabricacion, precioBase, color) {

    override fun calcularPrecioFinal(): Double {
        var precio = super.calcularPrecioFinal()

        if (cilindradas > 500) {
            precio *= 1.15
        }

        if (esElectrica) {
            precio += 300
        }

        return precio
    }
}



