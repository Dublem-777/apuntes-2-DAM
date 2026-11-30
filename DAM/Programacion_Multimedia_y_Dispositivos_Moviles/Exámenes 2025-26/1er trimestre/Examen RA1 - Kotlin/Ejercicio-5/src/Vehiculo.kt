open class Vehiculo(
    marca: String = "Genérica",
    val modelo: String,
    añoFabricacion: Int = 2020,
    val precioBase: Double = 10000.0,
    val color: Color = Color.BLANCO
) {
    val marca: String
    var añoFabricacion: Int

    init {
        this.marca = validarMarca(marca)
        this.añoFabricacion = validarAño(añoFabricacion)
    }


    fun validarAño(año: Int): Int {
        if (año in 1900..2025) {
            return año
        } else {
            return 2020
        }
    }

    fun validarMarca(marca: String): String {
        if (!marca.isEmpty()) {
            return marca
        } else {
            return "Genérica"
        }
    }

    open fun calcularPrecioFinal(): Double {
        var precio = precioBase

        when (añoFabricacion) {
            in 2024..2025 -> (precio + 500)
            in 2020..2023 -> (precio + 200)
            in 1900..2019 -> (precio)
        }

        when (modelo) {
            "Deportivo" -> (precio + 1000)
            "Familiar" -> (precio + 300)
        }

        return precio
    }

}