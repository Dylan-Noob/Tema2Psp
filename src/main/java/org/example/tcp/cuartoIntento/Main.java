package org.example.tcp.cuartoIntento;

public class Main {
    public static void main(String[] args) throws InterruptedException {

        Thread servidor = new Thread(new Servidor());
        Thread cliente1 = new Thread(new Cliente());
        Thread cliente2 = new Thread(new Cliente());
        Thread cliente3 = new Thread(new Cliente());

        servidor.setName("[Servidor]");
        cliente1.setName("[Cliente-1]");
        cliente2.setName("[Cliente-2]");
        cliente3.setName("[Cliente-3]");

        servidor.start();
        Thread.sleep(2000);
        cliente1.start();
        cliente2.start();
        cliente3.start();

    }
}
