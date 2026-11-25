import java.awt.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Translator translator = new Translator();

        translator.addWord("hello", "привіт");
        translator.addWord("good", "добрий");
        translator.addWord("day", "день");
        translator.addWord("morning", "ранок");
        translator.addWord("evening", "вечір");

        translator.addWord("university", "університет");
        translator.addWord("student", "студент");
        translator.addWord("laboratory", "лабораторія");
        translator.addWord("work", "робота");
        translator.addWord("knowledge", "знання");
        translator.addWord("study", "навчатися");
        translator.addWord("defend", "захищати");
        translator.addWord("understand", "розуміти");

        translator.addWord("snow", "сніг");
        translator.addWord("winter", "зима");
        translator.addWord("spring", "весна");
        translator.addWord("sky", "небо");
        translator.addWord("wind", "вітер");
        translator.addWord("rain", "дощ");
        translator.addWord("cold", "холодний");
        translator.addWord("warm", "теплий");
        translator.addWord("outside", "надворі");

        translator.addWord("yesterday", "вчора");
        translator.addWord("today", "сьогодні");
        translator.addWord("tomorrow", "завтра");
        translator.addWord("now", "зараз");
        translator.addWord("always", "завжди");
        translator.addWord("never", "ніколи");

        translator.addWord("inspiration", "натхнення");
        translator.addWord("melancholy", "меланхолія");
        translator.addWord("eternity", "вічність");
        translator.addWord("silence", "тиша");
        translator.addWord("harmony", "гармонія");
        translator.addWord("tenderness", "ніжність");
        translator.addWord("wisdom", "мудрість");
        translator.addWord("courage", "сміливість");
        translator.addWord("freedom", "свобода");
        translator.addWord("attack on titan", "атака титанів");
        translator.addWord("beauty", "краса");
        translator.addWord("hope", "надія");
        translator.addWord("soul", "душа");
        translator.addWord("dream", "мрія");
        translator.addWord("sincerity", "щирість");
        translator.addWord("fascinating", "захопливий");
        translator.addWord("mysterious", "загадковий");

        translator.addWord("cat", "кіт");
        translator.addWord("kitten", "котик");
        translator.addWord("book", "книга");
        translator.addWord("poetry", "поезія");
        translator.addWord("music", "музика");
        translator.addWord("love", "любити");
        translator.addWord("read", "читати");
        translator.addWord("inspire", "надихати");
        translator.addWord("admire", "захоплюватися");
        translator.addWord("feel", "відчувати");

        translator.addWord("i", "я");
        translator.addWord("you", "ти");
        translator.addWord("we", "ми");
        translator.addWord("and", "і");
        translator.addWord("or", "або");
        translator.addWord("but", "але");
        translator.addWord("very", "дуже");

        System.out.print("Кількість слів, які ви хочете додати:" + " ");
        int count = Integer.parseInt(scanner.nextLine());

        for (int i = 0; i < count; i++) {
            System.out.print("Англійське слово: ");
            String english = scanner.nextLine();

            System.out.print("Український переклад: ");
            String ukrainian = scanner.nextLine();

            translator.addWord(english, ukrainian);
        }
        // Введення та переклад фрази
        System.out.print("Введіть англійську фразу: ");
        String phrase = scanner.nextLine();

        String translation = translator.translate(phrase);
        System.out.println("Переклад: " + translation);

        scanner.close();
    }

}
