package ru.demo.socket.inc;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(8080)) {
            System.out.println("Сервер ждёт клиентов...");
            int number = 0;
            while (true) {
                Socket socket = serverSocket.accept();
                int id = ++number;
                // каждый клиент обслуживается в своём потоке
                new Thread(() -> handle(socket, id)).start();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void handle(Socket socket, int id) {
        System.out.println("Клиент " + id + " подключился");
        try (socket;
             InputStream in = socket.getInputStream();
             OutputStream out = socket.getOutputStream()) {
            int request;
            while ((request = in.read()) != -1) {
                System.out.println("Клиент " + id + " прислал: " + request);
                out.write(request + 1);
                out.flush();
            }
        } catch (IOException e) {
            System.out.println("Ошибка у клиента " + id + ": " + e.getMessage());
        }
        System.out.println("Клиент " + id + " отключился");
    }
}
