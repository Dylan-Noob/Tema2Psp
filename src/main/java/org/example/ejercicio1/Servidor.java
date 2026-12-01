//package org.example.ejercicio1;
//
//import java.io.File;
//import java.io.IOException;
//import java.net.DatagramPacket;
//import java.net.DatagramSocket;
//import java.net.SocketException;
//
//public class Servidor implements Runnable {
//    @Override
//    public void run() {
//        try(DatagramSocket socket = new DatagramSocket(5000)) {
//
//            byte[]datos = new byte[1024];
//            DatagramPacket paquete = new DatagramPacket(datos,datos.length);
//
//            try {
//                System.out.println(" Esperando algun mensaje...");
//                socket.receive(paquete);
//                String mensaje = new String(paquete.getData(), 0, paquete.getLength());
//                System.out.println(paquete.getAddress()+" ha enviado: "+ mensaje);
//                if (mensaje.equalsIgnoreCase("1")){
//                    File carpeta = new File("C:/Ficheros");
//                    String[] ficheros = carpeta.list();
//                    System.out.println("Enviando los ficheros en la carpeta Ficheros...");
//                    StringBuilder sb = new StringBuilder();
//                    if (ficheros != null) {
//                        for (String nombre : ficheros) {
//                            sb.append(nombre).append("\n");
//                        }
//                    }
//                    String en = sb.toString();
//                    byte[]datosEnviar = en.getBytes();
//                    DatagramPacket paqueteEnviar = new DatagramPacket(datosEnviar, datosEnviar.length, paquete.getAddress(), paquete.getPort());
//                    try {
//                        socket.send(paqueteEnviar);
//                    } catch (IOException e) {
//                        throw new RuntimeException(e);
//                    }
//                } else if (mensaje.equalsIgnoreCase("2")) {
//                    String preguntarFichero = " Dime el nombre del fichero:";
//                    byte[]datosEnviar = en.getBytes();
//                    DatagramPacket paqueteEnviar = new DatagramPacket(datosEnviar, datosEnviar.length, paquete.getAddress(), paquete.getPort());
//                    try {
//                        socket.send(paqueteEnviar);
//                    } catch (IOException e) {
//                        throw new RuntimeException(e);
//                    }
//
//                }
//            } catch (IOException e) {
//                System.out.println(" Fallo 2");
//                throw new RuntimeException(e);
//            }
//
//
//        } catch (SocketException e) {
//            System.out.println("Fallo 1");
//            throw new RuntimeException(e);
//        }
//    }
//}
