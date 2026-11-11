package task4;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.net.UnknownHostException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

// Завдання 4: підрахунок частоти тегів на сторінці за URL
public class Task4 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введіть URL сторінки (наприклад, https://example.com): ");
        if (!scanner.hasNextLine()) {
            return;
        }
        String address = scanner.nextLine().trim();

        try {
            String html = downloadPage(address);
            Map<String, Integer> counts = countTags(html);
            if (counts.isEmpty()) {
                System.out.println("На сторінці не знайдено тегів.");
                return;
            }
            printByName(counts);
            printByFrequency(counts);
        } catch (IllegalArgumentException | MalformedURLException e) {
            System.out.println("Некоректна адреса: " + address);
        } catch (UnknownHostException e) {
            System.out.println("Сайт не знайдено: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Не вдалося завантажити сторінку: " + e.getMessage());
        }
    }

    // Читає HTML-код сторінки построково в один рядок
    public static String downloadPage(String address) throws IOException {
        URL url = URI.create(address).toURL();
        URLConnection connection = url.openConnection();
        // Деякі сайти не віддають сторінку програмам без User-Agent
        connection.setRequestProperty("User-Agent", "Mozilla/5.0");

        StringBuilder html = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                html.append(line).append('\n');
            }
        }
        return html.toString();
    }

    // Рахуємо лише відкриваючі теги: <div ...>. Закриваючі </div> не враховуються,
    // бо після "<" там стоїть "/", а не літера.
    public static Map<String, Integer> countTags(String html) {
        // Прибираємо HTML-коментарі, щоб не рахувати теги всередині них
        String text = html.replaceAll("(?s)<!--.*?-->", "");

        Map<String, Integer> counts = new HashMap<>();
        Matcher matcher = Pattern.compile("<([a-zA-Z][a-zA-Z0-9]*)").matcher(text);
        while (matcher.find()) {
            String tag = matcher.group(1).toLowerCase();
            counts.put(tag, counts.getOrDefault(tag, 0) + 1);
        }
        return counts;
    }

    // а) TreeMap автоматично впорядковує ключі (теги) в лексикографічному порядку
    public static void printByName(Map<String, Integer> counts) {
        System.out.println();
        System.out.println("Теги в лексикографічному порядку:");
        Map<String, Integer> sorted = new TreeMap<>(counts);
        for (Map.Entry<String, Integer> entry : sorted.entrySet()) {
            System.out.printf("%-12s %d%n", entry.getKey(), entry.getValue());
        }
    }

    // б) Сортуємо за частотою, а при однаковій частоті — за назвою тегу
    public static void printByFrequency(Map<String, Integer> counts) {
        System.out.println();
        System.out.println("Теги в порядку зростання частоти:");
        List<Map.Entry<String, Integer>> entries = new ArrayList<>(counts.entrySet());
        entries.sort((a, b) -> {
            int result = a.getValue().compareTo(b.getValue());
            if (result == 0) {
                result = a.getKey().compareTo(b.getKey());
            }
            return result;
        });
        for (Map.Entry<String, Integer> entry : entries) {
            System.out.printf("%-12s %d%n", entry.getKey(), entry.getValue());
        }
    }
}
