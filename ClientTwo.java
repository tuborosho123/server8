package ru.demo.socket.inc;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Scanner;

// Числа вводит пользователь
public class ClientTwo {
    public static void main(String[] args) {
        try (Socket socket = new Socket("localhost", 8080);
             InputStream in = socket.getInputStream();
             OutputStream out = socket.getOutputStream()) {
            Scanner scanner = new Scanner(System.in);
            while (true) {
                System.out.println("Введите число от 1 до 254 (0 для выхода):");
                if (!scanner.hasNextInt()) {
                    break;
                }
                int number = scanner.nextInt();
                if (number == 0) {
                    break;
                }
                if (number < 1 || number > 254) {
                    System.out.println("Число вне диапазона");
                    continue;
                }
                out.write(number);
                out.flush();
                System.out.println("прислал сервер: " + in.read());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
