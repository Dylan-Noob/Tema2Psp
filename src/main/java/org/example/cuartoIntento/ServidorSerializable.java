package org.example.cuartoIntento;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutput;
import java.io.ObjectOutputStream;
import java.net.DatagramPacket;
import java.net.DatagramSocket;

public class ServidorSerializable {

    public static void main(String[] args) throws IOException {
        DatagramSocket socket = new DatagramSocket(5000);
        while (true){



            byte[]datos = new byte[1024];

            DatagramPacket paquete = new DatagramPacket(datos, datos.length);
            System.out.println(" Esperando mensaje...");
            socket.receive(paquete);

            String mensaje = new String(
                    paquete.getData(),0, paquete.getLength()
            );

            System.out.println(paquete.getAddress()+" ha enviado: "+mensaje);

            if (mensaje.equalsIgnoreCase("hola")){

                System.out.println(" Devolviendo un coche ");

                Coche coche = new Coche("GXSA 123", "Rojo");

                ByteArrayOutputStream bytes = new ByteArrayOutputStream();
                ObjectOutputStream salida = new ObjectOutputStream(bytes);

                salida.writeObject(coche);
                salida.flush();

                byte[] datosEnviar = bytes.toByteArray();

                DatagramPacket paqueteRespuesta = new DatagramPacket(
                        datosEnviar,datosEnviar.length,paquete.getAddress(),paquete.getPort()
                );

                socket.send(paqueteRespuesta);

            }

        }
    }

}
