---
asignatura: PSyP
tema: 1-2
convocatoria: 2025-26 · 1.er trimestre
tipo: examen
fecha: 2025-11-06
tags:
  - DAM/examen
  - DAM/psyp/subprocesos
---

# Examen 2025-26 · PSyP · RA1 · Procesos

> [!info] Origen
> [[DAM/Programacion_de_Servicios_y_Procesos/Indice|Programación de Servicios y Procesos]] · Examen real del curso **2025-26** · **1.er trimestre** · RA1
> **Módulo del año pasado:** PSPRO
> **Fecha:** hacia el 06/11/2025 (fecha de los archivos)
> **Archivos:** `Exámenes 2025-26/1er trimestre/Examen RA1 - Procesos/`

> [!warning] Solución de un compañero, sin corregir
> El código es lo que entregó un compañero del curso pasado, **no** la corrección del profesor: puede tener fallos o estar incompleto. Se guarda tal cual, sin retocar.

## Enunciado

Es el mismo examen que ya estaba en la bóveda: el enunciado completo y el proyecto resuelto están en [[3.4 Examen del año pasado]] (proyecto `CharacterCounterExamen`). Aquí solo se guarda el **intento de un compañero**, escrito en un editor de texto: está a medias y no compila.

## Código entregado

### `MainAnalyzer.txt`

```java
Public class MainAnalyzer {
	String cadena = ["Hola", "Adios", "Buenas noches"]
	
	String rutaEjecutable = System.getProperty("Java.home");
	Stirng classpath = System.getProperty("java.class.path");
	String class = CharacterCounter.class.getName();

	Stirng directorioTrabajo = System.
	

	ProcessBuilder pbV = new ProcessBuilder ("Java", "-cp", classpath, class, "vowels");

	pbV.redirectError(ProcessBuilder.Redirect.INHERIT);

	
	ProcessBuilder pbC = new ProcessBuilder ()


	Process process = pbv.Start();
	Procees rocessC = pbC.Start();
	
	
	try(BufferReader reader = new BufferReader(New OutputStreamWriter(process.getOutputStream())))){
	String line

		while((line = reader.readLine()) != null) {
						
		}

	} catch(IOException e) { 
		System.err.println(e.getMessage())
	}

	try(BufferReader reader = new BufferReader(New OutputStreamWriter(processC.getOutputStream())))){
		String line

			while((line = reader.readLine()) != null) {
						
			}

		} catch(IOException e) { 
			System.err.println(e.getMessage())
		}

}
```

### `CharacterCounter.txt`

```java
Public Class CharacterCounter {

	Public static void main(String [] args){
		
		if(args.lengt != 1 || !args[0].contains.tolowercase("vowels) || 1args[0].contains.tolowercase("consonants")){
			System.err.println(Error: Invalid mode)
			System.exit(1)
		}

		String mode = args[0].tolowercase()
			
		String debugMode = System.getEnv("DEBUG_MODE");
		boolean debugModeS

		if(debugMode == null){
			debugModeS = false
		} else {
			debugModeS = true;
		}

		BufferReader reader = new BufferReader(new InputStream(System.in))
		String line; 
		int total = 0;
		

		while((line = reader.readLine() != null){
			int count = 0
			for(char c = linea.tocharSequence(){
			if(mode.equals("vowels")){
				if(){
					count++
				}
			} else {
				count++
			}
		
			total = count

			if (debugModeS) {
				System.err.printf("[PID: %d] Line parsed. Found %d %s", .pid(), contador, mode);		
			}
		}

		

		System.out.printf("Total vowels: %d", total);
		System.exit(0);
		
	}
}
```

## Relaciones

- [[3.4 Examen del año pasado]] — enunciado y solución del mismo examen.
- [[02 - Gestión de procesos#2.2 Gestión de subprocesos]] · [[02 - Gestión de procesos#2.3 Flujos de comunicación entre procesos]] · [[02 - Gestión de procesos#2.4 Finalización de subprocesos]]
- Otros exámenes de 2025-26: [[Examen 2025-26 - PSyP RA2 Hilos (1T)]] · [[Examen 2025-26 - PSyP RA3 Sockets (2T)]] · [[Examen 2025-26 - PSyP RA4 API REST (2T)]]
