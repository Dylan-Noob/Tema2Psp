package org.example.quintoIntento;

import org.example.cuartoIntento.Coche;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.SocketException;

public class Servidor implements Runnable {


    @Override
    public void run() {

        while (true){

            try(DatagramSocket socket = new DatagramSocket(5000)) {

                byte[]datos = new byte[1024];

                DatagramPacket paquete = new DatagramPacket(datos, datos.length);

                try {
                    System.out.println(" Esperando el mensaje...");
                    socket.receive(paquete);
                    String mensaje = new String(paquete.getData(),0, paquete.getLength());
                    System.out.println(paquete.getAddress()+" ha enviado: "+mensaje);
                    if (mensaje.equalsIgnoreCase("dame un coche pe")){
                        System.out.println(" cargando coche...");
                        Coche coche = new Coche("XXXX 123", "Verde");



                        ByteArrayOutputStream byteCoche = new ByteArrayOutputStream();
                        ObjectOutputStream salida = new ObjectOutputStream(byteCoche);

                        salida.writeObject(coche);
                        salida.flush();

                        byte[]datosCoche = byteCoche.toByteArray();

                        DatagramPacket paqueteCoche = new DatagramPacket(datosCoche, datosCoche.length, paquete.getAddress(), paquete.getPort());

                        try {
                            System.out.println(" Coche enviado ");
                            socket.send(paqueteCoche);
                        } catch (IOException e) {
                            System.out.println("Pene 1");
                            throw new RuntimeException(e);
                        }


                    }


                } catch (IOException e) {
                    System.out.println(" pene 2");
                    throw new RuntimeException(e);
                }
                System.out.println(" Esperando 20 segundos");
                try {
                    Thread.sleep(10000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }

            } catch (SocketException e) {
                System.out.println(" pene 3 servidor");
                throw new RuntimeException(e);
            }

        }

    }
}
