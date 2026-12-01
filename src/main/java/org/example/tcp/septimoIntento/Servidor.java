package org.example.tcp.septimoIntento;

import org.example.tcp.sextoIntento.Cliente;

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
        List<Contacto> contactos = new ArrayList<>(List.of(
                new Contacto("Pepe", "666123456"),
                new Contacto("Ana", "612345678"),
                new Contacto("Carlos", "698765432"),
                new Contacto("Lucía", "654321987"),
                new Contacto("Manolo", "677889900")
        ));
        try (ServerSocket servidor = new ServerSocket(5000)) {
            while (true){
                Socket cliente = servidor.accept();
                new Thread(() -> {
                    try(cliente;
                        ObjectOutputStream escritor = new ObjectOutputStream(cliente.getOutputStream());
                        ObjectInputStream lector = new ObjectInputStream(cliente.getInputStream())) {
                        while (true){
                            String mensaje = (String) lector.readObject();
                            System.out.println("Servidor: "+mensaje);
                            switch (mensaje){
                                case "1":
                                    System.out.println("Servidor: Enviando la lista de contactos...");
                                    escritor.writeObject(contactos);
                                    escritor.flush();
                                    break;
                                case "2":
                                    System.out.println("Servidor: Buscando al ñemon");
                                    String nombre = (String) lector.readObject();
                                    Contacto buscado = null;
                                    for (Contacto contacto : contactos){
                                        if (contacto.getNombre().equalsIgnoreCase(nombre)){
                                            buscado = contacto;
                                        }
                                    }
                                    escritor.writeObject(buscado);
                                    escritor.flush();
                            }

                        }
                    } catch (IOException | ClassNotFoundException e) {
                        throw new RuntimeException(e);
                    }
                }).start();
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
