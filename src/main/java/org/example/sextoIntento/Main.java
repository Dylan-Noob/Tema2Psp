package org.example.sextoIntento;

public class Main {
    public static void main(String[] args) {

        Thread servidor = new Thread(new Sevidor());
        Thread cliente1 = new Thread(new Cliente());
        Thread cliente2 = new Thread(new Cliente());
        Thread cliente3 = new Thread(new Cliente());

        servidor.setName("[Servidor]");
        cliente1.setName("[Cliente-1]");
        cliente2.setName("[Cliente-2]");
        cliente3.setName("[Cliente-3]");

        servidor.start();
        cliente1.start();
        cliente2.start();
        cliente3.start();


    }
}
