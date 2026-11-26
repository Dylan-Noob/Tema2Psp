package org.example.tcp.tercerIntento;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.Scanner;

public class ClienteHilo implements Runnable{
    Scanner scanner = new Scanner(System.in);
    @Override
    public void run() {
        try (Socket socket = new Socket("localhost", 5000);
             PrintWriter pincel = new PrintWriter(socket.getOutputStream(),true)){
            System.out.println(Thread.currentThread().getName()+" Se ha conseguido la conexion:");
            while (true) {
                System.out.println(Thread.currentThread().getName()+" Mensaje a enviar:");
                String mensaje = scanner.nextLine();
                pincel.println(mensaje);
            }


        } catch (UnknownHostException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
