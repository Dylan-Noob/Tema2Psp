package org.example.tcp.novenoIntento;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public class Servidor implements Runnable{
    @Override
    public void run() {
        List<Libro> libros = new ArrayList<>(List.of(
                new Libro("Don Quijote de la Mancha", "Miguel de Cervantes", 1605, "Novela"),
                new Libro("1984", "George Orwell", 1949, "Ciencia ficción"),
                new Libro("El Principito", "Antoine de Saint-Exupéry", 1943, "Fantasía")
        ));

        try (ServerSocket servidor = new ServerSocket(5000)){
            while (true){
                Socket cliente = servidor.accept();
                new Thread(() -> {
                    try (cliente;
                         ObjectOutputStream escritor = new ObjectOutputStream(cliente.getOutputStream());
                         ObjectInputStream lector = new ObjectInputStream(cliente.getInputStream())){
                        while (true){
                         String opcion = (String) lector.readObject();
                         switch (opcion){
                             case "1":
                                 escritor.writeObject(libros);
                                 break;
                             case "2":
                                 String tituloBuscar = (String) lector.readObject();
                                 Libro libroBuscado = null;
                                 for (Libro libro : libros){
                                     if (libro.getTitulo().equalsIgnoreCase(tituloBuscar)){
                                         libroBuscado = libro;
                                         break;
                                     }
                                 }
                                 escritor.writeObject(libroBuscado);
                                 break;
                             case "3":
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
