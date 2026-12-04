import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;
import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.CyclicBarrier;

public class Main {

    private static final int STUDENTS = 10;
    private static final int TESTS = 3;

    // TODO 1: declara la señal de salida que da el profesor (una sola vez)
    // TODO 2: declara la barrera que espera a los STUDENTS alumnos entre test y test y, al abrirse, ejecuta nextTest()

    // Número del test que empieza al abrirse la barrera (el 1 lo da el profesor). Solo lo toca la acción de la barrera
    private static int nextTest = 2;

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

    // Acción de la barrera: la ejecuta una sola vez el último alumno en llegar
    private static void nextTest() {
        log("--- todos han terminado: empieza el test del tema " + nextTest + " ---");
        nextTest++;
    }

    // Lo que hace el profesor: tarda de 2 a 4 s y da la salida
    private static void teacher() {
        try {
            log("prepara el examen");
            work(2000, 4000);
            log("--- se puede comenzar: empieza el test del tema 1 ---");
            // TODO 3: da la salida a todos los alumnos
        } catch (InterruptedException e) {
            log("no puede dar el examen");
        }
    }

    // Lo que hace cada alumno: espera la salida y hace los 3 tests esperando a todos entre uno y otro
    private static void student() {
        try {
            log("llega al aula y espera");
            // TODO 4: espera a que el profesor dé la salida
            for (int test = 1; test <= TESTS; test++) {
                work(1000, 3000);
                log("termina el test del tema " + test);
                // TODO 5: si no es el último test, espera a que terminen todos antes de seguir
            }
            log("entrega el examen al profesor");
        } catch (InterruptedException | BrokenBarrierException e) {
            log("no puede terminar el examen");
        }
    }

    public static void main(String[] args) {
        // TODO 6: crea y arranca el hilo "Profesor" y los STUDENTS hilos "Alumno i"
    }

}
