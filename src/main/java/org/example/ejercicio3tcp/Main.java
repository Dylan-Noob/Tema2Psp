package org.example.ejercicio3tcp;

public class Main {
    public static void main(String[] args) throws InterruptedException {

        Thread servidor = new Thread(new Servidor());
        Thread cliente = new Thread(new Cliente());

        servidor.start();
        cliente.start();

        Thread.sleep(10000);

        while (servidor.isAlive()){
            System.out.println("1");
            Thread.sleep(1000);
        }
        while (cliente.isAlive()){
            System.out.println("2");
            Thread.sleep(1000);
        }

    }
}
