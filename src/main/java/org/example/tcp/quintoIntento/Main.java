package org.example.tcp.quintoIntento;

public class Main {
    public static void main(String[] args) throws InterruptedException {

        Thread servidor = new Thread(new Servidor());
        Thread cliente = new Thread(new Cliente());

        servidor.setName("[Servidor]");
        cliente.setName("[Cliente]");

        servidor.start();
        Thread.sleep(1000);
        cliente.start();

    }
}
