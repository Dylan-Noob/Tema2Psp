package org.example.primerIntento;

import java.io.IOException;
import java.net.*;

public class Cliente {

    public static void main(String[] args) throws IOException {

        DatagramSocket whatsappCliente = new DatagramSocket();

        String mensaje = " Mama abre ";

        byte[]datos = mensaje.getBytes();

        InetAddress ip = InetAddress.getByName("localhost");

        DatagramPacket paquete = new DatagramPacket(datos, datos.length, ip, 5000);

        whatsappCliente.send(paquete);

        //Recibimos el mensaje de vuelta

        byte[]datosR = new byte[1024];
        DatagramPacket paqueteR = new DatagramPacket(datosR, datosR.length);

        whatsappCliente.receive(paqueteR);

        String dj = new String(paqueteR.getData(),0, paqueteR.getLength());

        System.out.println(dj);

    }

}
