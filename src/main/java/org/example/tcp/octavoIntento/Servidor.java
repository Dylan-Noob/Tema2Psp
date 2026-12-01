package org.example.tcp.octavoIntento;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

public class Servidor implements Runnable{
    @Override
    public void run() {
        Path directorio = Path.of("imagenes");
        try (ServerSocket servidor = new ServerSocket(5000)){
            while (true){
                Socket cliente = servidor.accept();
                new Thread(() -> {
                    try(cliente;
                        ObjectOutputStream escritor = new ObjectOutputStream(cliente.getOutputStream());
                        ObjectInputStream lector = new ObjectInputStream(cliente.getInputStream())) {

                        while (true){
                            String opcion = (String) lector.readObject();

                            switch (opcion){
                                case "1":
                                    System.out.println("Servidor: Enviando el listado de imagenes...");

                                    List<String> imagenes = new ArrayList<>();
                                    try (Stream<Path> archivos = Files.list(directorio)){
                                        archivos.filter(path -> path.getFileName().toString().endsWith(".jpg"))
                                                .map(path -> path.getFileName().toString())
                                                .forEach(s -> imagenes.add(s));
                                    }
                                    escritor.writeObject(imagenes);
                                    escritor.flush();
                                    break;

                                case "2":
                                    String imagenBuscar = lector.readObject().toString();
                                    try (Stream<Path> archivos = Files.list(directorio)){
                                        Optional<Path> imagen = archivos.filter(path -> path.getFileName()
                                                .toString().equalsIgnoreCase(imagenBuscar)).findFirst();

                                        if (imagen.isPresent()){
                                            byte[]img = Files.readAllBytes(imagen.get());
                                            System.out.println("Servidor: se encontro la imagen");
                                            escritor.writeObject(img);
                                            escritor.flush();
                                        } else {
                                            System.out.println("No se encontro la imagen");
                                            escritor.writeObject(null);
                                            escritor.flush();
                                        }


                                    }
                                    break;

                                case "3":
                                    System.out.println("Servidor: apagando servidor...");
                                    return;
                            }
                        }


                    } catch (IOException | ClassNotFoundException e) {
                        throw new RuntimeException(e);
                    }
                }).start();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
