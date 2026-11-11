package task3;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

// Завдання 3: шифрування і дешифрування тексту через FilterWriter / FilterReader
public class Task3 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String text = readText(scanner, "Введіть текст для шифрування: ");
        char key = readKey(scanner);
        String path = readText(scanner, "Введіть шлях та ім'я файлу для зашифрованого тексту: ");

        try {
            encrypt(text, key, path);
            System.out.println("Текст зашифровано і записано у файл: " + path);
            System.out.println("Вміст файлу: " + readFile(path));

            String decrypted = decrypt(path, key);
            System.out.println("Розшифрований текст: " + decrypted);
            System.out.println("Збігається з початковим: " + decrypted.equals(text));
        } catch (IOException e) {
            System.out.println("Помилка роботи з файлом: " + e.getMessage());
        }
    }

    // Записує текст у файл через EncryptWriter, тому у файлі він уже зашифрований
    public static void encrypt(String text, char key, String path) throws IOException {
        try (EncryptWriter writer = new EncryptWriter(new FileWriter(path, StandardCharsets.UTF_8), key)) {
            writer.write(text);
        }
    }

    // Читає файл через DecryptReader, тому отримуємо вже розшифрований текст
    public static String decrypt(String path, char key) throws IOException {
        StringBuilder result = new StringBuilder();
        try (DecryptReader reader = new DecryptReader(new FileReader(path, StandardCharsets.UTF_8), key)) {
            int c;
            while ((c = reader.read()) != -1) {
                result.append((char) c);
            }
        }
        return result.toString();
    }

    // Звичайне читання файлу без розшифрування, щоб показати зашифрований вміст
    public static String readFile(String path) throws IOException {
        StringBuilder result = new StringBuilder();
        try (FileReader reader = new FileReader(path, StandardCharsets.UTF_8)) {
            int c;
            while ((c = reader.read()) != -1) {
                result.append((char) c);
            }
        }
        return result.toString();
    }

    // Читає непорожній рядок, поки користувач не введе правильне значення
    private static String readText(Scanner scanner, String prompt) {
        System.out.print(prompt);
        while (true) {
            String line = scanner.nextLine();
            if (!line.trim().isEmpty()) {
                return line;
            }
            System.out.print("Значення не може бути порожнім. Спробуйте ще раз: ");
        }
    }

    // Ключ — рівно один символ
    private static char readKey(Scanner scanner) {
        System.out.print("Введіть ключовий символ: ");
        while (true) {
            String line = scanner.nextLine();
            if (line.length() == 1) {
                return line.charAt(0);
            }
            System.out.print("Потрібно ввести рівно один символ. Спробуйте ще раз: ");
        }
    }
}
