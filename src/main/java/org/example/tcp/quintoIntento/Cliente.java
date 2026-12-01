package org.example.tcp.quintoIntento;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.Scanner;

public class Cliente implements Runnable{

    @Override
    public void run() {
        Scanner scanner = new Scanner(System.in);
        try(Socket socket = new Socket("localhost",5000);
        PrintWriter pincel = new PrintWriter(socket.getOutputStream(),true)) {
            while (true){

                System.out.println(Thread.currentThread().getName()+" Escribe algo:");
                pincel.println(scanner.nextLine());
                try (Scanner entrada = new Scanner(socket.getInputStream())){
                    System.out.println(Thread.currentThread().getName()+" esperando respuesta");
                    System.out.println(Thread.currentThread().getName()+entrada.nextLine());
                }
            }


        } catch (UnknownHostException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
