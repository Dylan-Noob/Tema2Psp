package org.example.ejercicio3tcp;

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
                System.out.println("1 - Listar libros\n2 - Buscar libro por titulo\n3 - Salir");
                String opcion = scanner.nextLine();
                switch (opcion){
                    case "1":
                        String mensaje = "1";
                        escritor.writeObject(mensaje);
                        List<Libro>libros = (List<Libro>) lector.readObject();
                        for (Libro libro : libros){
                            System.out.println(libro);
                        }
                        break;
                    case "2":
                        String mensaje1 = "2";
                        escritor.writeObject(mensaje1);
                        System.out.println("Digame el nombre del libro a buscar:");
                        String libroBuscar = scanner.nextLine();
                        escritor.writeObject(libroBuscar);
                        System.out.println("Esperando el libro...");
                        Libro libro = (Libro) lector.readObject();
                        if (libro == null){
                            throw new IllegalCallerException("NO EXISTE!!!!!!!!!!!");
                        }
                        System.out.println(libro);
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
