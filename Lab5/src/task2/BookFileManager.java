package task2;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class BookFileManager {

    public void save(Book[] books, String path) throws IOException {
        try (FileOutputStream file = new FileOutputStream(path);
             ObjectOutputStream out = new ObjectOutputStream(file)) {

            out.writeObject(books);
        }
    }

    public Book[] load(String path) throws IOException, ClassNotFoundException {
        try (FileInputStream file = new FileInputStream(path);
             ObjectInputStream in = new ObjectInputStream(file)) {

            return (Book[]) in.readObject();
        }
    }
}