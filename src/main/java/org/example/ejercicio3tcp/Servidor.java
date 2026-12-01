package org.example.ejercicio3tcp;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

public class Servidor implements Runnable{
    @Override
    public void run() {
        List<Libro> libros = new ArrayList<>();
        libros.add(new Libro("Cien años de soledad", "Gabriel García Márquez", 1967, "Realismo mágico"));
        libros.add(new Libro("1984", "George Orwell", 1949, "Ciencia ficción"));
        libros.add(new Libro("Don Quijote de la Mancha", "Miguel de Cervantes", 1605, "Novela clásica"));
        libros.add(new Libro("El código Da Vinci", "Dan Brown", 2003, "Misterio"));
        libros.add(new Libro("Sapiens: De animales a dioses", "Yuval Noah Harari", 2011, "Historia"));
        AtomicBoolean interruptor = new AtomicBoolean(true);

        try(ServerSocket servidor = new ServerSocket(5000)) {
            while (interruptor.get()) {
                Socket cliente = servidor.accept();
                new Thread(() -> {
                    try(cliente;
                        ObjectOutputStream escritor = new ObjectOutputStream(cliente.getOutputStream());
                        ObjectInputStream lector = new ObjectInputStream(cliente.getInputStream())) {
                        while (true){
                            String mensaje = (String) lector.readObject();
                            switch (mensaje){
                                case "1":
                                    System.out.println("Servidor: Enviado lista de libros...");
                                    escritor.writeObject(libros);
                                    escritor.flush();
                                    break;

                                case "2":
                                    System.out.println("Servidor: Buscando el libro...");
                                    String nombreLibro = (String) lector.readObject();
                                    Libro libroBuscado = null;
                                    for (Libro libro : libros){
                                        if (libro.getTitulo().equalsIgnoreCase(nombreLibro)){
                                            libroBuscado = libro;
                                            break;
                                        }
                                    }
                                    escritor.writeObject(libroBuscado);
                                    escritor.flush();
                                    break;
                                case "3":
                                    cliente.close();
                                    break;

                            }
                        }
                    } catch (IOException | ClassNotFoundException e) {
                        System.out.println("Se ha desconecta el cliente");
                        interruptor.set(false);
                    }
                }).start();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
