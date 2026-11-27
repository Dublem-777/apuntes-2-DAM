// Lavavajillas que da vueltas mientras esté encendido; otro hilo lo apaga
public class DishwasherMachine implements Runnable {

    // volatile: cada lectura va a memoria principal, así ve el cambio que hace otro hilo
    private volatile boolean running = true;

    public void stop() {
        running = false;
    }

    @Override
    public void run() {
        long cycles = 0;
        while (running) {
            cycles++;
        }
        System.out.printf("Lavavajillas apagado tras %d vueltas\n", cycles);
    }

}
