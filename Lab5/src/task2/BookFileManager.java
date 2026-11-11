package task2;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

// Уся робота з файлами: збереження і читання масиву книг
public class BookFileManager {

    // Масив записується цілком одним об'єктом (серіалізація за замовчуванням)
    public void save(Book[] books, String path) throws IOException {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(path))) {
            out.writeObject(books);
        }
    }

    // ClassCastException виникне, якщо у файлі збережено не масив книг
    public Book[] load(String path) throws IOException, ClassNotFoundException {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(path))) {
            return (Book[]) in.readObject();
        }
    }
}
