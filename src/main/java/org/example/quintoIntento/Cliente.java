package org.example.quintoIntento;


import org.example.cuartoIntento.Coche;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.net.*;

public class Cliente implements Runnable{
    @Override
    public void run() {

        while (true){

            try (DatagramSocket socket = new DatagramSocket()){

                String mensaje = "dame un coche pe";

                InetAddress ip = InetAddress.getByName("localhost");

                byte[]datos = mensaje.getBytes();

                DatagramPacket paquete = new DatagramPacket(datos, datos.length, ip, 5000);

                System.out.println(" Mensaje enviado");

                socket.send(paquete);

                System.out.println(" Esperando a recibir el coche...");
                byte[]datosCoche = new byte[4096];
                DatagramPacket paqueteCoche = new DatagramPacket(datosCoche, datosCoche.length);
                try {

                    socket.receive(paqueteCoche);

                    ByteArrayInputStream byteArray= new ByteArrayInputStream(paqueteCoche.getData(),0, paqueteCoche.getLength());
                    ObjectInputStream entrada = new ObjectInputStream(byteArray);



                    Coche coche = (Coche) entrada.readObject();

                    System.out.println(coche);


                } catch (ClassNotFoundException | IOException e) {
                    System.out.println("pene 1 cliente");
                    throw new RuntimeException(e);
                }


            } catch (IOException e) {
                System.out.println(" pene 2");
                throw new RuntimeException(e);
            }

        }

    }
}
