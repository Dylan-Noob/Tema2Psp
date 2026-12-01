package org.example.tcp.sextoIntento;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class Servidor implements Runnable{

    @Override
    public void run() {
        try(ServerSocket servidor = new ServerSocket(5000)) {
            while (true){
                Socket cliente = servidor.accept();
                new Thread(() -> {
                    try (cliente;
                         ObjectInputStream lector = new ObjectInputStream(cliente.getInputStream())){

                        Coche coche = (Coche) lector.readObject();

                        System.out.println(coche);

                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    } catch (ClassNotFoundException e) {
                        throw new RuntimeException(e);
                    }
                }).start();

                return;
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
