package org.example.sextoIntento;

import java.io.IOException;
import java.net.*;

public class Sevidor implements Runnable{
    @Override
    public void run() {
        try(DatagramSocket socket = new DatagramSocket()) {

            System.out.println(Thread.currentThread().getName()+" enviare un mensaje en 5 segundos");
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            InetAddress ip= InetAddress.getByName("225.1.2.3");
            String mensaje = " Mamenme el bicho cablones ";
            byte[]datos = mensaje.getBytes();
            DatagramPacket paquete = new DatagramPacket(datos,datos.length,ip,5000);

            try {
                System.out.println(Thread.currentThread().getName()+" Mensaje enviado");
                socket.send(paquete);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

        } catch (SocketException | UnknownHostException e) {
            System.out.println("Fallo 1");
            throw new RuntimeException(e);
        }
    }
}
