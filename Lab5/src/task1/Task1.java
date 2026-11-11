package task1;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

// Завдання 1: знайти у файлі рядок з найбільшою кількістю слів
public class Task1 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введіть шлях та ім'я файлу: ");
        if (!scanner.hasNextLine()) {
            return;
        }
        String path = scanner.nextLine().trim();

        try {
            String line = findLineWithMaxWords(path);
            if (line == null) {
                System.out.println("У файлі немає жодного слова.");
            } else {
                System.out.println("Рядок з найбільшою кількістю слів (" + countWords(line) + "):");
                System.out.println(line);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Файл не знайдено або його неможливо відкрити: " + path);
        } catch (IOException e) {
            System.out.println("Помилка читання файлу: " + e.getMessage());
        }
    }

    // Читає файл построково. Якщо кілька рядків мають однакову кількість слів,
    // повертається перший з них. null — якщо у файлі немає слів.
    public static String findLineWithMaxWords(String path) throws IOException {
        String bestLine = null;
        int maxWords = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(path, StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                int words = countWords(line);
                if (words > maxWords) {
                    maxWords = words;
                    bestLine = line;
                }
            }
        }
        return bestLine;
    }

    // Словом вважаємо будь-яку послідовність символів між пробілами
    public static int countWords(String line) {
        String text = line.trim();
        if (text.isEmpty()) {
            return 0;
        }
        return text.split("\\s+").length;
    }
}
