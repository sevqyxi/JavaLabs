package task1;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введіть шлях до файлу: ");
        String path = scanner.nextLine();

        try {
            String result = findLineWithMaxWords(path);

            if (result == null) {
                System.out.println("У файлі немає слів");
            } else {
                System.out.println("Результат: " + result);
                System.out.println("Кількість слів: " + countWords(result));
            }
        } catch (IOException e) {
            System.out.println("Помилка читання файлу: " + e.getMessage());
        }
    }

    public static String findLineWithMaxWords(String path) throws IOException {
        String maxLine = null;
        int maxWords = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(path, StandardCharsets.UTF_8))) {
            String line = reader.readLine();

            while (line != null) {
                int words = countWords(line);

                if (words > maxWords) {
                    maxWords = words;
                    maxLine = line;
                }
                line = reader.readLine();
            }
        }

        return maxLine;
    }

    public static int countWords(String line) {
        line = line.trim();

        if (line.isEmpty()) {
            return 0;
        }

        String[] words = line.split("\\s+");
        return words.length;
    }
}
