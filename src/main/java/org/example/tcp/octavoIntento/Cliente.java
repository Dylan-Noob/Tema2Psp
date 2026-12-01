package org.example.tcp.octavoIntento;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.List;
import java.util.Scanner;

public class Cliente implements Runnable{
    @Override
    public void run() {
        Scanner scanner = new Scanner(System.in);
        try (Socket socket = new Socket("localhost",5000);
             ObjectOutputStream escritor = new ObjectOutputStream(socket.getOutputStream());
             ObjectInputStream lector = new ObjectInputStream(socket.getInputStream())){
            while (true){
                System.out.println("1 - Listar imagenes\n3 - Cerrar cliente");
                String opcion = scanner.nextLine();
                switch (opcion){
                    case "1":
                        escritor.writeObject("1");
                        List<String> imagenes = (List<String>) lector.readObject();
                        imagenes.forEach(System.out::println);
                        break;

                    case "2":
                        escritor.writeObject("2");
                        String imagenBuscar = scanner.nextLine();
                        escritor.writeObject(imagenBuscar);
                        byte[]img = (byte[]) lector.readObject();
                        System.out.println("Imagen encontrada: "+img);
                        break;

                    case "3":
                        escritor.writeObject("3");
                        return;
                }
            }
        } catch (UnknownHostException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}
