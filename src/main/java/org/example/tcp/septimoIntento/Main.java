package org.example.tcp.septimoIntento;

public class Main {

    public static void main(String[] args) {
        Thread servidor = new Thread(new Servidor());
        Thread cliente = new Thread(new Cliente());
        Thread cliente1 = new Thread(new Cliente());
        Thread cliente2 = new Thread(new Cliente());
        Thread cliente3 = new Thread(new Cliente());

        servidor.start();
        cliente.start();


    }

}
