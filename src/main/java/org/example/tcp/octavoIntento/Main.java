package org.example.tcp.octavoIntento;

public class Main {
    public static void main(String[] args) {

        Thread servidor = new Thread(new Servidor());
        Thread cliente = new Thread(new Cliente());

        servidor.start();
        cliente.start();

    }
}
