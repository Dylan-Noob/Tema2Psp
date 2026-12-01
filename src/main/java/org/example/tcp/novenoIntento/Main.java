package org.example.tcp.novenoIntento;

public class Main {
    public static void main(String[] args) {

        Thread servidor = new Thread(new Servidor());
        Thread cliente = new Thread(new Cliente());

        servidor.setName("[Servidor] ");
        cliente.setName("[Cliente] ");

        servidor.start();
        cliente.start();
    }
}
