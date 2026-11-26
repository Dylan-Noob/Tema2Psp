package org.example.terecerIntento;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ServidorHilo servidorHilo = new ServidorHilo();
        Thread hiloServidor = new Thread(servidorHilo);

        hiloServidor.start();

        scanner.nextLine();

        servidorHilo.detener();

    }
}
