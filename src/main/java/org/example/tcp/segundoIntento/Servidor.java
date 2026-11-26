package org.example.tcp.segundoIntento;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

public class Servidor {
    public static void main(String[] args) {
        while (true){
            try(ServerSocket servidor = new ServerSocket(5000)) {

                System.out.println(" Esperando a realizar la conexion...");
                try(Socket cliente = servidor.accept();
                    Scanner entrada = new Scanner(cliente.getInputStream())) {

                    String mensaje = entrada.nextLine();
                    System.out.println(cliente.getInetAddress()+" Ha enviado"+ mensaje);


                } catch (Exception e){
                    System.out.println("ola que");
                }

            } catch (IOException e) {
                System.out.println("hola mama");
                throw new RuntimeException(e);
            }
        }
    }
}
