package org.example.tcp.primerIntento;

import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

public class Servidor {
    public static void main(String[] args) {
        try(ServerSocket servidor = new ServerSocket(5000)) {

            System.out.println("Servidor: Esperando cliente....");

            try(Socket cliente = servidor.accept();
                Scanner entrada = new Scanner(cliente.getInputStream())) {
                System.out.println("Servidor: Cliente conectado");

                String mensaje  = entrada.nextLine();

                System.out.println(cliente.getInetAddress()+" Ha enviado: "+ mensaje);

                System.out.println(" Respondiendo...");

                PrintWriter pincel = new PrintWriter(cliente.getOutputStream(),true);
                pincel.println("tu puta madre");
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
