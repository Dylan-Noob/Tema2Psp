package org.example.segundoIntento;

import javax.xml.crypto.Data;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.SocketException;
import java.util.Scanner;

public class ServidorWhile {

    public static void main(String[] args) throws IOException, InterruptedException {
        Scanner scanner = new Scanner(System.in);
        DatagramSocket socket = new DatagramSocket(5000);
        while (true){


            byte[]datos = new byte[1024];

            DatagramPacket paquete = new DatagramPacket(datos, datos.length);


            System.out.println(" Esperando mensaje...");
            socket.receive(paquete);

            String mensaje = new String(
                    paquete.getData(),0, paquete.getLength()
            );

            System.out.println(paquete.getAddress()+" ha escrito: "+ mensaje);

            if (mensaje.equalsIgnoreCase("autodestruccion")){
                System.out.println(" Borrando System32...");
                Thread.sleep(10000);
                return;
            }

            System.out.println(" Escribir Respuesta: ");

            String mensajeEnviar = scanner.nextLine();

            byte[]datosEnviar = mensajeEnviar.getBytes();

            DatagramPacket paqueteEnviar = new DatagramPacket(datosEnviar, datosEnviar.length, paquete.getAddress(),paquete.getPort());

            System.out.println(" Enviando respuesta...");

            socket.send(paqueteEnviar);

        }

    }
}
