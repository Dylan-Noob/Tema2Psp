package org.example.primerIntento;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.SocketException;

public class Servidor {

    public static void main(String[] args) throws IOException {
        //Recibir el mensaje
        DatagramSocket whatsappServidor = new DatagramSocket(5000);

        byte[]datos = new byte[1024];

        DatagramPacket paquete = new DatagramPacket(datos, datos.length);
        System.out.println("Esperando a recibir un mensaje");
        whatsappServidor.receive(paquete);

        String mensajeRecibido = new String(paquete.getData(), 0, paquete.getLength());

        System.out.println(" Mensaje recibido: " + mensajeRecibido);

        //Devolvemos un mensaje

        String mensajeDevulta = "daskdasd";

        byte[]devolver = mensajeDevulta.getBytes();

        DatagramPacket paqueteDevolver = new DatagramPacket(devolver, devolver.length, paquete.getAddress(), paquete.getPort());

        whatsappServidor.send(paqueteDevolver);

    }

}
