import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

// Reloj compartido: da el instante actual con el mismo formato para todos los mensajes
public class Clock {

    private final DateTimeFormatter format = DateTimeFormatter.ofPattern("HH:mm:ss");

    public String now() {
        return LocalTime.now().format(format);
    }

}
