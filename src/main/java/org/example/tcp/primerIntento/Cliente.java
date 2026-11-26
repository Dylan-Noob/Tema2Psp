package org.example.tcp.primerIntento;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.Scanner;

public class Cliente {
    public static void main(String[] args) {

        try (Socket socket = new Socket("localhost", 5000);
             PrintWriter salida = new PrintWriter(socket.getOutputStream(), true)) {

            salida.println("Hola mama huevardo");
            System.out.println("Cliente: Mensaje enviado");

            Scanner entrada = new Scanner(socket.getInputStream());
            String mensaje = entrada.nextLine();
            System.out.println("Cliente: el servidor ha enviado: "+ mensaje);
        } catch (UnknownHostException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }


    }
}
