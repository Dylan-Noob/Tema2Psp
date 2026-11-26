package org.example.tcp.cuartoIntento;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

public class Servidor implements Runnable{
    @Override
    public void run() {
        try(ServerSocket servidor = new ServerSocket(5000)) {
            int contador = 0;
            while (true){
                Socket cliente = servidor.accept();
                contador++;
                System.out.println(Thread.currentThread().getName()+" he atendido a "+ contador+ " Clientes" );
                new Thread(()->{
                    try(cliente;
                        Scanner entrada = new Scanner(cliente.getInputStream())) {
                        System.out.println("Se acaba de crear un nuevo hilo "+Thread.currentThread().getName() );

                        while(entrada.hasNextLine()){
                            String mensaje =entrada.nextLine();
                            System.out.println(Thread.currentThread().getName()+ " ha enviado: "+mensaje);
                        }

                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }).start();

            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
