package task3;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.ResourceBundle;
import java.util.Scanner;
import java.util.logging.*;

public class Main {

    private static final Logger logger = Logger.getLogger(Main.class.getName());

    private static ResourceBundle messages = ResourceBundle.getBundle(
            "location.messages", Locale.forLanguageTag("uk"));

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

        Scanner scanner = new Scanner(System.in);

        logger.info(messages.getString("started"));

        while (true) {
            System.out.println("\n1. " + messages.getString("encrypt"));
            System.out.println("2. " + messages.getString("language"));
            System.out.println("0. " + messages.getString("exit"));
            System.out.print(messages.getString("choice") + " ");

            String choice = scanner.nextLine();

            if (choice.equals("1")) {
                processText(scanner);
            } else if (choice.equals("2")) {
                changeLanguage(scanner);
            } else if (choice.equals("0")) {
                break;
            } else {
                logger.warning(messages.getString("invalidChoice"));
            }
        }

        logger.info(messages.getString("finished"));
        fileHandler.close();
        scanner.close();
    }

    public static void changeLanguage(Scanner scanner) {
        System.out.println("1. Українська");
        System.out.println("2. English");

        String choice = scanner.nextLine();

        if (choice.equals("1")) {
            messages = ResourceBundle.getBundle(
                    "location.messages", Locale.forLanguageTag("uk"));
        } else if (choice.equals("2")) {
            messages = ResourceBundle.getBundle(
                    "location.messages", Locale.ENGLISH);
        } else {
            logger.warning(messages.getString("invalidChoice"));
        }
    }

    public static void processText(Scanner scanner) {
        logger.finest(messages.getString("waiting"));

        System.out.print(messages.getString("text") + " ");
        String text = scanner.nextLine();

        System.out.print(messages.getString("key") + " ");
        String keyText = scanner.nextLine();

        if (keyText.length() != 1) {
            logger.warning(messages.getString("invalidKey"));
            return;
        }

        char key = keyText.charAt(0);

        System.out.print(messages.getString("path") + " ");
        String path = scanner.nextLine();

        logger.fine(messages.getString("path") + " " + path);

        try {
            encrypt(text, key, path);
            logger.info(messages.getString("saved"));

            System.out.println(messages.getString("encrypted") + " " + readFile(path));
            System.out.println(messages.getString("decrypted") + " " + decrypt(path, key));

            logger.info(messages.getString("success"));

        } catch (IOException e) {
            logger.severe(messages.getString("error") + " " + e.getMessage());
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