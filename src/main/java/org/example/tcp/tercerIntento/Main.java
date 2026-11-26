package org.example.tcp.tercerIntento;

public class Main {
    public static void main(String[] args) throws InterruptedException {


        Thread servidor = new Thread(new ServidorHilo());
        Thread cliente1 = new Thread(new ClienteHilo());
        Thread cliente2 = new Thread(new ClienteHilo());

        cliente1.setName("[Cliente-1]");
        cliente2.setName("[Cliente-2]");
        servidor.start();
        Thread.sleep(2000);

        cliente1.start();
        Thread.sleep(2000);
        cliente2.start();

    }
}
