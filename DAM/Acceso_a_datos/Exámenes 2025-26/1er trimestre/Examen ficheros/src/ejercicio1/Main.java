package ejercicio1;

import java.io.IOException;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class Main {
    static void main() {
        new Main().show();
    }

    public void show(){
        String directorioActual = System.getProperty("user.dir");
        long tamArchivo;
        String tam;

       try{
           Path carpeta = Paths.get("ExamFiles");
           if(Files.notExists(carpeta)){
               Files.createDirectories(carpeta);
               System.out.printf("\nCarpeta creada en: %s", carpeta.toAbsolutePath());
           }

           Path archivo = Paths.get("ExamFiles", "myInfo.txt");
           if(Files.notExists(archivo)){
               Files.createFile(archivo);
               System.out.printf("\nArchivo creado en: %s", archivo.toAbsolutePath());
           }

           List<String> lineas = new ArrayList<>();
           lineas.add("Yeray Atalaya Martín");
           lineas.add("Directorio Actual: " + directorioActual);
           lineas.add(archivo.toAbsolutePath().toString());

           Files.write(archivo,lineas);

           tamArchivo = Files.size(archivo);
           tam = "Tamaño del archivo: " + tamArchivo;
           lineas.add(tam);

           Files.write(archivo,lineas);

           Path subCarpeta = Paths.get("ExamFiles", "subFolder");
           if(Files.notExists(subCarpeta)){
               Files.createDirectory(subCarpeta);
               System.out.printf("\nSubcarpeta creada en: %s", subCarpeta.toAbsolutePath());
           }

           Path archivoCopia = Paths.get("ExamFiles","subFolder", "myInfoCopy.txt");
           System.out.printf("\nArchivo creado en: %s", archivoCopia.toAbsolutePath());
           Files.copy(archivo,archivoCopia);
           System.out.printf("\nEl archivo \"%s\" se ha copiado en el archivo \"%s\" correctamente.",archivo.getFileName(),archivoCopia.getFileName());

       } catch (IOException e) {
           System.out.printf("\nError E/S: %s", e.getMessage());
       }
    }
}
