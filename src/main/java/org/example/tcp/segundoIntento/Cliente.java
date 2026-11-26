package org.example.tcp.segundoIntento;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.Scanner;

public class Cliente {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true){
            try(Socket socket = new Socket("localhost", 5000);
            PrintWriter pincel = new PrintWriter(socket.getOutputStream(),true)) {

                System.out.println("Escriba lo que le quiere mandar al servidor:");
                String mensaje = scanner.nextLine();
                pincel.println(mensaje);
                System.out.println(" Mensaje enviado");


            } catch (UnknownHostException e) {
                throw new RuntimeException(e);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

        }
    }
}
