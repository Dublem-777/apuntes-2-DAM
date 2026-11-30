import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Cliente implements Runnable {
    private int cantNum;


    @Override
    public void run() {
        List<Integer> nums = new ArrayList<>();
        Random random = new Random();
        int n;
        String result;

        try (Socket socket = new Socket("localHost", 12345)) {
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            out.println("request");
            if ("ready".equals(in.readLine())) {
                cantNum = random.nextInt(9) + 2;
                out.println(cantNum);

                for (int i = 0; i < cantNum; i++) {
                    n = random.nextInt(10) + 1;
                    nums.add(n);
                    out.println(n);
                }
            }

            result = in.readLine();
            System.out.printf("\n[Cliente] - Cantidad enviada: %d", cantNum);
            System.out.printf("\n[Cliente] - Lista enviada: %s", nums);
            System.out.printf("\n[Cliente] - Suma recibida: %s", result);
            out.println("bye");


        } catch (Exception e) {
            System.err.printf("Error: %s", e.getMessage());
        }
    }
}
