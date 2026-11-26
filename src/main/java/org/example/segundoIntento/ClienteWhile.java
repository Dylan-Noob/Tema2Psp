package org.example.segundoIntento;

import java.io.IOException;
import java.net.*;
import java.util.Scanner;

public class ClienteWhile {

    public static void main(String[] args) throws IOException {

        Scanner scanner = new Scanner(System.in);
        DatagramSocket socket = new DatagramSocket();
        while (true){



            System.out.println(" Escriba el mensaje a enviar: ");
            String mensaje = scanner.nextLine();

            InetAddress ip = InetAddress.getByName("192.168.50.48");

            byte[]datos = mensaje.getBytes();

            DatagramPacket paquete = new DatagramPacket(datos, datos.length, ip, 5000);

            socket.send(paquete);

            System.out.println(" Paquete enviado ");

            System.out.println(" Esperando respuesta...");

            byte[] datosRespuesta = new byte[1024];

            DatagramPacket paqueteRespuesta = new DatagramPacket(datosRespuesta, datosRespuesta.length);

            socket.receive(paqueteRespuesta);

            String mensajeRecibido = new String(
                paqueteRespuesta.getData(),0, paqueteRespuesta.getLength()
            );

            System.out.println(paqueteRespuesta.getAddress()+" ha escrito: "+ mensajeRecibido);

        }

    }

}
