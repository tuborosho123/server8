package ru.demo.socket.inc;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

// Автоматически считает до 10
public class ClientOne {
    public static void main(String[] args) {
        try (Socket socket = new Socket("localhost", 8080);
             InputStream in = socket.getInputStream();
             OutputStream out = socket.getOutputStream()) {
            int response = 1;
            out.write(response);
            System.out.println("отправлено серверу: " + response);

            while ((response = in.read()) != -1) {
                System.out.println("прислал сервер: " + response);
                if (response >= 10) {
                    break;
                }
                out.write(response);
                out.flush();
                System.out.println("отправлено серверу: " + response);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
