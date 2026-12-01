package org.example.imagenes;

public class Main {
    public static void main(String[] args) {

        Thread servidor = new Thread(new Servidor());
        servidor.start();

    }
}
