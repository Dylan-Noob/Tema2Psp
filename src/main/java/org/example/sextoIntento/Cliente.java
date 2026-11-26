package org.example.sextoIntento;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.MulticastSocket;

public class Cliente implements Runnable{
    @Override
    public void run() {
        try(MulticastSocket socket = new MulticastSocket(5000)) {
            InetAddress ip = InetAddress.getByName("225.1.2.3");
            socket.joinGroup(ip);

            byte[]datos = new byte[1024];
            DatagramPacket paquete = new DatagramPacket(datos,datos.length);

            System.out.println(Thread.currentThread().getName()+" Esperando al recibir un mensaje");
            socket.receive(paquete);

            String mensaje = new String(
                    paquete.getData(),0,paquete.getLength()
            );

            System.out.println(Thread.currentThread().getName()+" Mensaje recibido: "+ mensaje);


        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
