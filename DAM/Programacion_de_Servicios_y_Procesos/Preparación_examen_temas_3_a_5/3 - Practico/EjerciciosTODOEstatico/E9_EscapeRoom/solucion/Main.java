import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;
import java.util.concurrent.Phaser;

public class Main {

    private static final int PLAYERS = 4;
    private static final int ROOMS = 3;

    // (1) declara el objeto para PLAYERS jugadores que van de sala en sala; al acabar cada sala muestra "   >>> Sala N superada (quedan X jugadores) <<<" y termina tras ROOMS salas o si no queda nadie
    private static final Phaser escapeRoom = new Phaser(PLAYERS) {
        @Override
        protected boolean onAdvance(int phase, int registeredParties) {
            System.out.println("   >>> Sala " + (phase + 1) + " superada (quedan " + registeredParties + " jugadores) <<<");
            return phase + 1 == ROOMS || registeredParties == 0;
        }
    };

    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("HH:mm:ss");
    private static final Random random = new Random();

    // Muestra la hora, el nombre del hilo que lo ejecuta y el mensaje
    private static void log(String message) {
        System.out.printf("[%s] %s: %s%n", LocalTime.now().format(FORMAT), Thread.currentThread().getName(), message);
    }

    // Simula un trabajo: duerme el hilo actual entre min y max milisegundos
    private static void work(int min, int max) throws InterruptedException {
        Thread.sleep(min + random.nextInt(max - min + 1));
    }

    // Lo que hace cada jugador. El que tiene quitter = true se rinde al acabar la sala 1
    private static void play(boolean quitter) {
        try {
            for (int room = 1; room <= ROOMS; room++) {
                work(300, 1200);
                log("resuelve su enigma de la sala " + room);
                if (quitter && room == 1) {
                    log("se agobia y se va");
                    // (2) avisa de que ha llegado y se da de baja sin esperar a nadie
                    escapeRoom.arriveAndDeregister();
                    return;
                }
                // (3) espera a que los demás resuelvan su enigma de esta sala
                escapeRoom.arriveAndAwaitAdvance();
            }
            log("¡ha escapado!");
        } catch (InterruptedException e) {
            log("se queda encerrado");
        }
    }

    public static void main(String[] args) {
        for (int i = 1; i <= PLAYERS; i++) {
            boolean quitter = (i == PLAYERS);   // el último jugador se rinde
            new Thread(() -> play(quitter), "Jugador " + i).start();
        }
    }

}
