package org.example.tcp.quintoIntento;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

public class Servidor implements Runnable{
    @Override
    public void run() {
        try(ServerSocket servidor = new ServerSocket(5000)) {
            while (true){
                Socket cliente = servidor.accept();

                new Thread(() -> {
                    try(cliente;
                        Scanner entrada = new Scanner(cliente.getInputStream())) {

                        while (entrada.hasNextLine()){
                            String mensajeRecibido = entrada.nextLine();
                            System.out.println(Thread.currentThread().getName()+" "+mensajeRecibido);
                            if (mensajeRecibido.equalsIgnoreCase("1")){
                                System.out.println(Thread.currentThread().getName()+" Me has mandado un 1, devolviendo lista de 67...");
                                try (PrintWriter pincel = new PrintWriter(cliente.getOutputStream(),true)){
                                    pincel.println("pepe, manolo, lifilla");
                                }
                            }
                        }

                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }).start();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
