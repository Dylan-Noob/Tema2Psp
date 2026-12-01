package org.example.tcp.septimoIntento;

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
        try (Socket socket = new Socket("localhost", 5000);
             ObjectOutputStream escritor = new ObjectOutputStream(socket.getOutputStream());
             ObjectInputStream lector = new ObjectInputStream(socket.getInputStream())){
            while (true){
                System.out.println("Cliente: Envia un mensaje:");
                String mensaje = scanner.nextLine();
                switch (mensaje){
                    case "1":
                        escritor.writeObject(mensaje);
                        escritor.flush();
                        System.out.println("Cliente: Esperando la lista del servidor");
                        List<Contacto> contactos = (List<Contacto>) lector.readObject();
                        for (Contacto contacto : contactos){
                            System.out.println("Ciente:" + contacto);
                        }
                        break;
                    case "2":
                        System.out.println("Cliente: Digame el nombre de la persona a buscar:");
                        String persona = scanner.nextLine();
                        escritor.writeObject(mensaje);
                        escritor.writeObject(persona);
                        escritor.flush();
                        System.out.println("Cliente: Mensaje 2 y nombre enviados...");
                        Contacto contacto = (Contacto) lector.readObject();
                        System.out.println("Cliente: contacto encontrado: "+ contacto);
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
