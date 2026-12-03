import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class Main {

    private static final int STUDENTS = 3;
    private static final int DEPOSITS = 4;
    private static final int BUS_PRICE = 300;

    private static final ReentrantLock lock = new ReentrantLock();
    // (1) crea la condición "hay bastante dinero" asociada al cerrojo
    private static final Condition enoughMoney = lock.newCondition();
    private static int savings = 0;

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

    // Mete dinero en la hucha común
    private static void deposit(int amount) {
        // (2) con el cerrojo: suma amount a savings, muéstralo y despierta a quien espere. Desbloquea siempre en un finally
        lock.lock();
        try {
            savings += amount;
            log("ingresa " + amount + " € (hucha: " + savings + " €)");
            enoughMoney.signalAll();
        } finally {
            lock.unlock();
        }
    }

    // Paga el autobús cuando haya dinero suficiente
    private static void payBus() throws InterruptedException {
        lock.lock();
        try {
            // (3) mientras no haya BUS_PRICE en la hucha, espera en la condición
            while (savings < BUS_PRICE) {
                log("faltan " + (BUS_PRICE - savings) + " €, espera");
                enoughMoney.await();
            }
            savings -= BUS_PRICE;
            log("paga el autobús. Sobran " + savings + " €");
        } finally {
            lock.unlock();
        }
    }

    // Lo que hace cada alumno: varios ingresos de 30 a 50 €
    private static void save() {
        try {
            for (int i = 0; i < DEPOSITS; i++) {
                work(300, 1000);
                deposit(30 + random.nextInt(21));
            }
        } catch (InterruptedException e) {
            log("deja de ahorrar");
        }
    }

    // Lo que hace el tesorero
    private static void treasurer() {
        try {
            payBus();
        } catch (InterruptedException e) {
            log("se queda sin viaje");
        }
    }

    public static void main(String[] args) {
        new Thread(Main::treasurer, "Tesorero").start();
        // (4) crea y arranca los STUDENTS hilos "Alumno i" que ejecuten save()
        for (int i = 1; i <= STUDENTS; i++) {
            new Thread(Main::save, "Alumno " + i).start();
        }
    }

}
