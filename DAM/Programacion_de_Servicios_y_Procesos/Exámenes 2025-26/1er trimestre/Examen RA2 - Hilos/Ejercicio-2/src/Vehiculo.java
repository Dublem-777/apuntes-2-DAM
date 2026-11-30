public class Vehiculo implements  Runnable{
    private final int idVehiculo;
    private final Parking parking;

    public Vehiculo(int idVehiculo, Parking parking){
        this.idVehiculo = idVehiculo;
        this.parking = parking;
    }

    @Override
    public void run() {
        parking.entrarParking(idVehiculo);
    }
}
