// Campana extractora: gira sin parar mientras esté encendida; la apaga otro hilo (el encargado)
public class Extractor implements Runnable {

    // volatile: el cambio que hace el encargado tiene que verlo el hilo de la campana
    private volatile boolean running = true;
    private final Clock clock;

    public Extractor(Clock clock) {
        this.clock = clock;
    }

    // La llama OTRO hilo (Main)
    public void stop() {
        running = false;
    }

    @Override
    public void run() {
        long turns = 0;
        // Bucle SIN dormir que solo mira la bandera: aquí es donde hace falta volatile
        while (running) {
            turns++;
        }
        System.out.printf("[%s] Campana apagada tras %d vueltas\n", clock.now(), turns);
    }

}
