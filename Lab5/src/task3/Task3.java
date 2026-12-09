package task3;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Task3 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введіть текст: ");
        String text = scanner.nextLine();

        System.out.print("Введіть ключ: ");
        String keyText = scanner.nextLine();

        if (keyText.length() != 1) {
            System.out.println("Ключ повинен містити один символ");
            return;
        }

        char key = keyText.charAt(0);

        System.out.print("Введіть шлях до файлу: ");
        String path = scanner.nextLine();

        try {
            encrypt(text, key, path);

            System.out.println("Зашифрований текст: " + readFile(path));
            System.out.println("Розшифрований текст: " + decrypt(path, key));

        } catch (IOException e) {
            System.out.println("Помилка роботи з файлом: " + e.getMessage());
        }
    }

    public static void encrypt(String text, char key, String path) throws IOException {
        try (EncryptWriter writer = new EncryptWriter(
                new FileWriter(path, StandardCharsets.UTF_8), key)) {

            writer.write(text);
        }
    }

    public static String decrypt(String path, char key) throws IOException {
        StringBuilder result = new StringBuilder();

        try (DecryptReader reader = new DecryptReader(
                new FileReader(path, StandardCharsets.UTF_8), key)) {

            int c = reader.read();

            while (c != -1) {
                result.append((char) c);
                c = reader.read();
            }
        }

        return result.toString();
    }

    public static String readFile(String path) throws IOException {
        StringBuilder result = new StringBuilder();

        try (FileReader reader = new FileReader(path, StandardCharsets.UTF_8)) {

            int c = reader.read();

            while (c != -1) {
                result.append((char) c);
                c = reader.read();
            }
        }

        return result.toString();
    }
}