package org.example.tcp.novenoIntento;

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
                System.out.println("1 - Listar libros\n2- Buscar Libro por titulo\n3 - Apagar cliente");
                System.out.print("Opcion: ");
                String opcion = scanner.nextLine();
                switch (opcion){
                    case "1":
                        escritor.writeObject(opcion);
                        List<Libro>libros = (List<Libro>) lector.readObject();
                        libros.forEach(System.out::println);
                        break;

                    case "2":
                        escritor.writeObject(opcion);
                        System.out.print("Titulo del libro a buscar: ");
                        String titulo = scanner.nextLine();
                        escritor.writeObject(titulo);
                        Libro libro = (Libro) lector.readObject();
                        if (libro == null){
                            System.out.println(" No fue posible encontrar el libro");
                            break;
                        }
                        System.out.println(libro);
                        break;

                    case "3":
                        escritor.writeObject(opcion);
                        System.out.println(Thread.currentThread().getName()+" Desconectado...");
                        return;
                    default:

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
