package org.example.tcp.cuartoIntento;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.Socket;
import java.net.UnknownHostException;

public class Cliente implements Runnable{
    @Override
    public void run() {
        try(Socket socket = new Socket("localhost", 5000);
            PrintWriter pincel = new PrintWriter(socket.getOutputStream(),true)) {

            System.out.println(Thread.currentThread().getName()+" Me he conectado con el servidor");
            System.out.println(Thread.currentThread().getName()+" Enviando mensaje...");
            String mensaje = "hola mucho gusto me llamo: "+Thread.currentThread().getName();
            pincel.println(mensaje);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
