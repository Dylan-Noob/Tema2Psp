package org.example.quintoIntento;

public class Main {
    public static void main(String[] args) throws InterruptedException {

        Thread servidor =new Thread(new Servidor());
        Thread cliente = new Thread(new Cliente());

        servidor.start();
        Thread.sleep(3000);
        cliente.start();

    }
}
