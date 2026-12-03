import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;
import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class Main {

    private static final int WORKERS = 3;
    private static final int TOYS = 5;
    private static final int BELT_CAPACITY = 2;

    // Cinta transportadora: cerrojo, condiciones y juguetes que hay en ella
    private static final ReentrantLock beltLock = new ReentrantLock();
    // (1) crea las dos condiciones de la cinta: "no está llena" (notFull) y "no está vacía" (notEmpty)
    private static final Condition notFull = beltLock.newCondition();
    private static final Condition notEmpty = beltLock.newCondition();
    private static int toysOnBelt = 0;
    private static int toysMade = 0;

    // (2) declara el objeto que espera a los WORKERS operarios; cuando acaban su pieza, el juguete va a la cinta con putOnBelt()
    private static final CyclicBarrier toyDone = new CyclicBarrier(WORKERS, Main::putOnBelt);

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

    // Deja un juguete terminado en la cinta (lo ejecuta el último operario en acabar)
    private static void putOnBelt() {
        beltLock.lock();
        try {
            // (3) mientras la cinta esté llena, espera; después deja el juguete (toysMade++ y toysOnBelt++), muéstralo y avisa al empaquetador
            while (toysOnBelt == BELT_CAPACITY) {
                log("cinta llena, la cadena se para");
                notFull.await();
            }
            toysMade++;
            toysOnBelt++;
            log("juguete " + toysMade + " a la cinta (en la cinta: " + toysOnBelt + ")");
            notEmpty.signal();
        } catch (InterruptedException e) {
            log("la cinta se atasca");
        } finally {
            beltLock.unlock();
        }
    }

    // Lo que hace el empaquetador: coge TOYS juguetes de la cinta y los empaqueta
    private static void pack() {
        try {
            for (int i = 1; i <= TOYS; i++) {
                beltLock.lock();
                try {
                    // (4) mientras la cinta esté vacía, espera; después coge un juguete, muéstralo y avisa a la cadena
                    while (toysOnBelt == 0) {
                        notEmpty.await();
                    }
                    toysOnBelt--;
                    log("coge un juguete para empaquetar (en la cinta: " + toysOnBelt + ")");
                    notFull.signal();
                } finally {
                    beltLock.unlock();
                }
                work(1500, 2000);   // empaquetar lleva tiempo, fuera del cerrojo
            }
            log("ha empaquetado los " + TOYS + " juguetes");
        } catch (InterruptedException e) {
            log("deja de empaquetar");
        }
    }

    // Lo que hace cada operario: monta su pieza en cada juguete y espera a los demás
    private static void assemble(String part) {
        try {
            for (int i = 1; i <= TOYS; i++) {
                work(200, 700);
                log("monta " + part + " del juguete " + i);
                // (5) espera a que los demás operarios terminen su pieza de este juguete
                toyDone.await();
            }
        } catch (InterruptedException | BrokenBarrierException e) {
            log("la cadena se ha roto");
        }
    }

    public static void main(String[] args) throws InterruptedException {
        String[] parts = {"las ruedas", "el chasis", "la pintura"};
        Thread packer = new Thread(Main::pack, "Empaquetador");
        packer.start();
        Thread[] workers = new Thread[WORKERS];
        // (6) crea y arranca los WORKERS operarios "Operario i", cada uno montando parts[i], guardándolos en el array
        for (int i = 0; i < WORKERS; i++) {
            String part = parts[i];
            workers[i] = new Thread(() -> assemble(part), "Operario " + (i + 1));
            workers[i].start();
        }
        // (7) espera a los operarios y al empaquetador y muestra "Turno terminado: N juguetes"
        for (Thread worker : workers) {
            worker.join();
        }
        packer.join();
        log("Turno terminado: " + toysMade + " juguetes");
    }

}
