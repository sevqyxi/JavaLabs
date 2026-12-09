package task4;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
// https://example.com
public class Task4 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введіть URL: ");
        String address = scanner.nextLine();

        try {
            String html = downloadPage(address);
            Map<String, Integer> counts = countTags(html);

            printByName(counts);
            printByFrequency(counts);

        } catch (IOException | IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }

    public static String downloadPage(String address) throws IOException {
        URL url = URI.create(address).toURL();
        URLConnection connection = url.openConnection();

        connection.setRequestProperty("User-Agent", "Mozilla/5.0");

        StringBuilder html = new StringBuilder();

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(connection.getInputStream(),
                        StandardCharsets.UTF_8))) {

            String line = reader.readLine();

            while (line != null) {
                html.append(line);
                html.append("\n");
                line = reader.readLine();
            }
        }

        return html.toString();
    }

    public static Map<String, Integer> countTags(String html) {
        html = html.replaceAll("(?s)<!--.*?-->", "");

        Map<String, Integer> counts = new HashMap<>();

        Pattern pattern = Pattern.compile("<([a-zA-Z][a-zA-Z0-9-]*)");
        Matcher matcher = pattern.matcher(html);

        while (matcher.find()) {
            String tag = matcher.group(1).toLowerCase();

            if (counts.containsKey(tag)) {
                counts.put(tag, counts.get(tag) + 1);
            } else {
                counts.put(tag, 1);
            }
        }

        return counts;
    }

    public static void printByName(Map<String, Integer> counts) {
        System.out.println("\nТеги за алфавітом:");

        Map<String, Integer> sorted = new TreeMap<>(counts);

        for (String tag : sorted.keySet()) {
            System.out.println(tag + ": " + sorted.get(tag));
        }
    }

    public static void printByFrequency(Map<String, Integer> counts) {
        System.out.println("\nТеги за частотою:");

        List<String> tags = new ArrayList<>(counts.keySet());

        tags.sort((a, b) -> counts.get(a).compareTo(counts.get(b)));

        for (String tag : tags) {
            System.out.println(tag + ": " + counts.get(tag));
        }
    }
}