package task2;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;
import java.util.logging.*;

public class Main {

    private static final Logger logger = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) throws IOException {
        logger.setUseParentHandlers(false);
        logger.setLevel(Level.FINE);

        ConsoleHandler consoleHandler = new ConsoleHandler();
        consoleHandler.setLevel(Level.WARNING);
        logger.addHandler(consoleHandler);

        FileHandler fileHandler = new FileHandler("program.log", true);
        fileHandler.setLevel(Level.FINE);
        fileHandler.setEncoding("UTF-8");
        fileHandler.setFormatter(new SimpleFormatter());
        logger.addHandler(fileHandler);

        logger.info("Програму запущено");

        try (Scanner scanner = new Scanner(System.in)) {
            logger.finest("Очікування введення даних");

            System.out.print("Введіть текст: ");
            String text = scanner.nextLine();

            System.out.print("Введіть ключ: ");
            String keyText = scanner.nextLine();

            if (keyText.length() != 1) {
                logger.warning("Ключ повинен містити один символ");
                return;
            }

            char key = keyText.charAt(0);

            System.out.print("Введіть шлях до файлу: ");
            String path = scanner.nextLine();

            logger.fine("Шлях до файлу: " + path);

            encrypt(text, key, path);
            logger.info("Текст зашифровано та записано у файл");

            System.out.println("Зашифрований текст: " + readFile(path));
            System.out.println("Розшифрований текст: " + decrypt(path, key));

            logger.info("Текст успішно розшифровано");

        } catch (IOException e) {
            logger.severe("Помилка роботи з файлом: " + e.getMessage());
        } finally {
            logger.info("Роботу програми завершено");
            fileHandler.close();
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