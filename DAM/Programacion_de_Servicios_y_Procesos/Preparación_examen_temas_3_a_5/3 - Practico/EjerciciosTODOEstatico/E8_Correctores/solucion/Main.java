import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Main {

    private static final int CORRECTORS = 3;
    private static final String[] STUDENTS = {"Ana", "Luis", "Marta", "Pablo", "Sara", "Iván"};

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

    // Corrige el examen de un alumno y devuelve su nota
    private static int correct(String student) throws InterruptedException {
        log("corrige el examen de " + student);
        work(300, 1000);
        int mark = 3 + random.nextInt(8);
        log(student + " saca un " + mark);
        return mark;
    }

    public static void main(String[] args) throws InterruptedException, ExecutionException {
        // (1) crea un pool con CORRECTORS hilos fijos
        ExecutorService pool = Executors.newFixedThreadPool(CORRECTORS);
        List<Future<Integer>> marks = new ArrayList<>();
        // (2) envía al pool una tarea por alumno que devuelva su nota con correct(...), y guarda cada Future en marks
        for (String student : STUDENTS) {
            marks.add(pool.submit(() -> correct(student)));
        }
        // (3) cierra el pool: ya no se van a enviar más tareas
        pool.shutdown();
        // (4) recoge todas las notas (esperando a cada una) y calcula la media
        int sum = 0;
        for (Future<Integer> mark : marks) {
            sum += mark.get();
        }
        log(String.format("media de la clase: %.2f", (double) sum / STUDENTS.length));
    }

}
