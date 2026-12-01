package org.example.imagenes;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;

public class Servidor implements Runnable{
    @Override
    public void run() {
        Path directorio = Path.of("imagenes");
        List<Path>imagenes;
        try (Stream<Path>archivos = Files.list(directorio)){
            imagenes = archivos.filter(path -> path.getFileName().toString().endsWith(".jpg")).toList();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        System.out.println(imagenes);
    }
}
