---
asignatura: PSyP
tema: 
convocatoria: 2025-26 · 2.º trimestre
tipo: examen
fecha: 2026-02-03
tags:
  - DAM/examen
  - DAM/psyp/sockets
---

# Examen 2025-26 · PSyP · RA3 · Sockets

> [!info] Origen
> [[DAM/Programacion_de_Servicios_y_Procesos/Indice|Programación de Servicios y Procesos]] · Examen real del curso **2025-26** · **2.º trimestre** · RA3
> **Módulo del año pasado:** PSPRO
> **Fecha:** hacia el 03/02/2026 (fecha de los archivos)
> **Archivos:** `Exámenes 2025-26/2º trimestre/Examen RA3 - Sockets/`

> [!warning] Solución de un compañero, sin corregir
> El código es lo que entregó un compañero del curso pasado, **no** la corrección del profesor: puede tener fallos o estar incompleto. Se guarda tal cual, sin retocar.

## Enunciado

**No hay enunciado**: solo el código. Es un cliente/servidor con `ServerSocket` y `Socket`, con un hilo (`ManejoCliente`) por cliente.

## Código entregado

### `Cliente.java`

```java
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
```

### `Main.java`

```java
public class Main {
    static void main() {
        new Thread(new Servidor()).start();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            System.err.printf("\nError: %s", e.getMessage());
        }

        new Thread(new Cliente()).start();
    }
}
```

### `ManejoCliente.java`

```java
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public class ManejoCliente implements Runnable {
    private final Socket socket;

    public ManejoCliente(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        int n, sum;
        List<Integer> nums = new ArrayList<>();

        try (BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            if ("request".equals(in.readLine())) {
                out.println("ready");
                int cant = Integer.parseInt(in.readLine());
                sum = 0;

                for (int i = 0; i < cant; i++) {
                    n = Integer.parseInt(in.readLine());
                    nums.add(n);
                    sum += n;
                }
                System.out.printf("[Servidor] - Cantidad enviada: %d", cant);
                System.out.printf("\n[Servidor] - Lista enviada: %s", nums);
                System.out.printf("\n[Servidor] - Suma recibida: %s\n", sum);
                out.println(sum);
            }

            if ("bye".equals(in.readLine())) {
                socket.close();
            }
        } catch (Exception e) {
            try {
                socket.close();
            } catch (IOException eo) {
                System.err.printf("\nError: %s", eo.getMessage());
            }
        }
    }
}
```

### `Servidor.java`

```java
import java.net.ServerSocket;
import java.net.Socket;

public class Servidor implements Runnable {
    private final int PUERTO = 12345;

    @Override
    public void run() {
        try (ServerSocket serverSocket = new ServerSocket(PUERTO)) {
            while (true) {
                Socket socketCliente = serverSocket.accept();
                new Thread(new ManejoCliente(socketCliente)).start();
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
```

## Relaciones

- Otros exámenes de 2025-26: [[Examen 2025-26 - PSyP RA1 Procesos (1T)]] · [[Examen 2025-26 - PSyP RA2 Hilos (1T)]] · [[Examen 2025-26 - PSyP RA4 API REST (2T)]]
