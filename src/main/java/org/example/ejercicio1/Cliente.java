package org.example.ejercicio1;

import java.io.IOException;
import java.net.*;
import java.util.Scanner;

public class Cliente implements Runnable{
    @Override
    public void run() {
        try(DatagramSocket socket = new DatagramSocket()) {
            Scanner scanner = new Scanner(System.in);
            System.out.println("Opciones:\n 1-listar ficheros\n 2-mostrar fichero");
            System.out.println(" Mensaje a enviar: ");
            String mensaje = scanner.nextLine();
            InetAddress ip =  InetAddress.getByName("localhost");
            byte[]datos = mensaje.getBytes();
            DatagramPacket paquete=  new DatagramPacket(datos,datos.length, ip, 5000);

            try {
                System.out.println(" Mensaje enviado");
                socket.send(paquete);

            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            System.out.println(" Esperando respuesta...");
            try {
                byte[]datosRecibir = new byte[1024];
                DatagramPacket paqueteRecibir = new DatagramPacket(datosRecibir, datosRecibir.length);
                socket.receive(paqueteRecibir);
                String mensajeRecibido = new String(paqueteRecibir.getData(),0,paqueteRecibir.getLength());
                System.out.println(paqueteRecibir.getAddress()+" ha enviado: "+ mensajeRecibido);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

        } catch (SocketException | UnknownHostException e) {
            throw new RuntimeException(e);
        }
    }
}
