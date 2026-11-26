package org.example.cuartoIntento;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.net.*;

public class ClienteSerializable{

    public static void main(String[] args) throws IOException, ClassNotFoundException {

        while (true){

            DatagramSocket socket = new DatagramSocket();

            InetAddress ip = InetAddress.getByName("localhost");
            String mensaje = "hola";

            byte[]datos = mensaje.getBytes();

            DatagramPacket paquete = new DatagramPacket(datos, datos.length, ip, 5000);

            System.out.println(" Enviamos el mensaje ");
            socket.send(paquete);
            System.out.println(" Esperando el coche...");

            byte[]cocheBytes = new byte[4096];

            DatagramPacket paqueteCoche = new DatagramPacket(cocheBytes, cocheBytes.length);

            socket.receive(paqueteCoche);

            ByteArrayInputStream nose = new ByteArrayInputStream(paqueteCoche.getData(),0,paqueteCoche.getLength());

            ObjectInputStream entrada = new ObjectInputStream(nose);

            Coche coche = (Coche) entrada.readObject();

            System.out.println(coche);



        }

    }

}
