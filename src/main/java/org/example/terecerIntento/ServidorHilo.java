package org.example.terecerIntento;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.SocketException;

public class ServidorHilo implements Runnable{

    private static volatile boolean stop = false;

    public void detener(){
        stop = true;
        System.out.println(" Deteniendo el servicio ");
    }

    @Override
    public void run() {


        try(DatagramSocket socket = new DatagramSocket(5000)) {

            socket.setSoTimeout(3000);
            while (!stop){

                byte[]datos = new byte[1024];

                DatagramPacket paquete = new DatagramPacket(datos, datos.length);

                try {
                    socket.receive(paquete);
                    String mensaje = new String(
                            paquete.getData(),0, paquete.getLength()
                    );
                    System.out.println(" Mensaje recibido: "+ mensaje);
                } catch (IOException e) {
                    System.out.println(" Pasaron 3 segundos y no llego nada \n volviendo a intentar...");
                }



            }


        } catch (SocketException e) {
            throw new RuntimeException(e);
        }
    }
}
