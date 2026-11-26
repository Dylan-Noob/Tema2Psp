package org.example.tcp.tercerIntento;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

public class ServidorHilo implements Runnable{
    @Override
    public void run() {
        try (ServerSocket servidor = new ServerSocket(5000)){

            System.out.println("Servidor: conexion...");

            try(Socket cliente = servidor.accept();
                Scanner entrada = new Scanner(cliente.getInputStream())) {
                System.out.println("Servidor: Se ha conectado correctamente con el cliente");
                while (true){
                    String mensaje = entrada.nextLine();
                    System.out.println("Servidor: El cliente ha enviado:" +  mensaje);
                    System.out.println("Servidor: Esperando...");
                }
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
