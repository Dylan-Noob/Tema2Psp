package org.example.udpObjetos;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.net.*;
import java.util.List;
import java.util.Scanner;

public class Cliente implements Runnable{
    @Override
    public void run() {
        try (DatagramSocket cliente = new DatagramSocket()){
            Scanner scanner = new Scanner(System.in);
            InetAddress ip = InetAddress.getByName("localhost");
            while (true){
                System.out.println("1 - Listar libros\n2 - Obtener info del libro por titulo\n3 - cerrar cliente");
                String opcion = scanner.nextLine();
                byte[]datos = opcion.getBytes();
                DatagramPacket paquete = new DatagramPacket(datos,datos.length,ip, 5000);
                cliente.send(paquete);
                switch (opcion){
                    case "1":

                        byte[]datosLista = new byte[9216];
                        DatagramPacket paqueteLista = new DatagramPacket(datosLista,datosLista.length);
                        cliente.receive(paqueteLista);

                        ByteArrayInputStream inputStream = new ByteArrayInputStream(paqueteLista.getData(), paquete.getOffset(), paqueteLista.getLength());
                        ObjectInputStream lector = new ObjectInputStream(inputStream);

                        List<Libro> libros = (List<Libro>) lector.readObject();

                        libros.forEach(System.out::println);

                        break;

                    case "2":

                        String titulo = scanner.nextLine();
                        System.out.println("Cliente: Has escrito " + titulo);
                        byte[]datosTitulo = titulo.getBytes();
                        DatagramPacket paqueteTitulo = new DatagramPacket(datosTitulo,datosTitulo.length,ip,5000);
                        cliente.send(paqueteTitulo);
                        System.out.println("Titulo enviado");

                        byte[]datosLibroBuscado = new byte[9216];
                        DatagramPacket paqueteLibroBuscado = new DatagramPacket(datosLibroBuscado,datosLibroBuscado.length,ip,5000);
                        cliente.receive(paqueteLibroBuscado);
                        System.out.println(" Cliente: acabo de recibir el libro buscado");

                        ByteArrayInputStream inputStream1 = new ByteArrayInputStream(paqueteLibroBuscado.getData(),0, paqueteLibroBuscado.getLength());
                        ObjectInputStream lector1 = new ObjectInputStream(inputStream1);

                        Libro libro = (Libro) lector1.readObject();
                        if (libro == null){
                            System.out.println("no fue posible encontrar su libro");
                            continue;
                        }
                        System.out.println("Libro buscado: "+libro);

                        break;
                }
            }
        } catch (SocketException e) {
            throw new RuntimeException(e);
        } catch (UnknownHostException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}
