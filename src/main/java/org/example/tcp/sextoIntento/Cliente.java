package org.example.tcp.sextoIntento;

import java.io.IOException;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.net.UnknownHostException;

public class Cliente implements Runnable{
    @Override
    public void run() {
        try (Socket socket = new Socket("localhost",5000)){
            while (true){
                Coche coche = new Coche("1234-DSA","Opel");
                ObjectOutputStream escritor = new ObjectOutputStream(socket.getOutputStream());
                escritor.writeObject(coche);
                escritor.flush();
                return;
            }
        } catch (UnknownHostException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
