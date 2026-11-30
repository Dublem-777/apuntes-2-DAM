fun main() {
    val Vehiculo = arrayOf(
        Coche("BMW", "Deportivo", 2024, 150000.0, Color.NEGRO, 4),
        Coche("Toyota", "Familiar", 2022, 15000.0, Color.ROJO, 4),
        Coche("Ford", "Super Deportivo", 2025, 250000.0, Color.BLANCO, 2),
        Motocicleta("Honda", "Deportivo", 2014, 10000.0, Color.NEGRO, 125, false),
        Motocicleta("BMW", "Otro", 1950, 30000.0, Color.AZUL, 350, false),
        Motocicleta("Yamaha", "Deportiva", 2025, 15000.0, Color.GRIS, 399, true),
        Vehiculo("Ford", "Genérico", 1999, 5000.0),
        Vehiculo("Peugeot", "Deportivo", 2025, 155000.0),
        Vehiculo("Seat", "Genérico", 2000, 10000.0),
        Vehiculo("Cupra", "Familiar", 2013, 10000.0),
    )

    var motos = 0.0;
    var coche = 0.0;
    var vehiculo = 0.0;

    for (veh in Vehiculo) {
        val precio = veh.calcularPrecioFinal()

        vehiculo += precio

        if (veh is Coche) {
            coche += precio
        } else if (veh is Motocicleta) {
            motos += precio
        }
    }
    
    print("Precio de los Vehiculos (Separados por Tipo)\n")
    println("\tPrecio total Motocicletas: $motos €")
    println("\tPrecio total Coches: $coche €")
    println("\tPrecio total de todos los vehículos: $vehiculo €")

}
