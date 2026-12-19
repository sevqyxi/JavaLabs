package task1;

import java.lang.reflect.Field;
import java.util.Scanner;

public class Main {

    static void changeString(String target, String replacement) throws ReflectiveOperationException {

        Field value = String.class.getDeclaredField("value");
        value.setAccessible(true);
        value.set(target, value.get(replacement));

        Field coder = String.class.getDeclaredField("coder");
        coder.setAccessible(true);
        coder.set(target, coder.get(replacement));
    }

    public static void main(String[] args) throws ReflectiveOperationException {
        Scanner scanner = new Scanner(System.in);

        String literal = "Hello, World!";
        System.out.println("Літерал до зміни: " + literal);
        changeString(literal, "Привіт, світ!");
        System.out.println("Літерал після зміни: " + literal);

        System.out.print("Введіть рядок: ");
        String input = scanner.nextLine();
        System.out.print("Введіть нове значення: ");
        String newValue = scanner.nextLine();

        System.out.println("Введений рядок до зміни: " + input);
        changeString(input, newValue);
        System.out.println("Введений рядок після зміни: " + input);
    }
}