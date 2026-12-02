package org.example.udpObjetos;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.List;

public class Servidor implements Runnable{
    @Override
    public void run() {
        List<Libro> libros = new ArrayList<>(List.of(
                new Libro("Don Quijote de la Mancha", "Miguel de Cervantes", 1605, "Novela"),
                new Libro("1984", "George Orwell", 1949, "Ciencia ficción"),
                new Libro("El Principito", "Antoine de Saint-Exupéry", 1943, "Fantasía")
        ));
        try (DatagramSocket servidor = new DatagramSocket(5000)){
            while (true){
                byte[]datos = new byte[9216];
                DatagramPacket paquete = new DatagramPacket(datos,datos.length);
                servidor.receive(paquete);
                String opcion = new String(paquete.getData(),paquete.getOffset(),paquete.getLength());
                switch (opcion){
                    case "1":
                        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
                        ObjectOutputStream escritor = new ObjectOutputStream(outputStream);

                        escritor.writeObject(libros);
                        escritor.flush();

                        byte[]datosLibros = outputStream.toByteArray();
                        DatagramPacket enviarLista = new DatagramPacket(datosLibros,datosLibros.length,paquete.getAddress(),paquete.getPort());

                        servidor.send(enviarLista);
                        break;
                    case "2":
                        byte[]datosTitulo = new byte[9216];
                        DatagramPacket paqueteTitulo = new DatagramPacket(datosTitulo,datosTitulo.length);
                        System.out.println("Servidor: Esperando");
                        servidor.receive(paqueteTitulo);
                        System.out.println("Servidor: termino de esperar");
                        String titulo = new String(paqueteTitulo.getData(),0, paqueteTitulo.getLength());
                        System.out.println("Servidor: Titulo recibido: "+ titulo);
                        Libro libroBuscado = null;
                        for (Libro libro : libros){
                            if (libro.getTitulo().equalsIgnoreCase(titulo)){
                                libroBuscado = libro;
                                break;
                            }
                        }
                        ByteArrayOutputStream outputStream1 = new ByteArrayOutputStream();
                        ObjectOutputStream escritor1 = new ObjectOutputStream(outputStream1);

                        escritor1.writeObject(libroBuscado);
                        escritor1.flush();

                        byte[]datosLibroBuscado = outputStream1.toByteArray();

                        DatagramPacket paqueteLibroBuscado= new DatagramPacket(datosLibroBuscado,datosLibroBuscado.length, paquete.getAddress(),paquete.getPort());
                        servidor.send(paqueteLibroBuscado);
                        System.out.println(" Libro enviado ");
                        break;
                }
            }
        } catch (SocketException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
