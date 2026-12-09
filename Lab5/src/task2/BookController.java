package task2;

import java.io.FileNotFoundException;
import java.io.IOException;

public class BookController {

    private final BookModel model;
    private final BookView view;
    private final BookFileManager fileManager = new BookFileManager();

    private boolean inputEnded = false;

    public BookController(BookModel model, BookView view) {
        this.model = model;
        this.view = view;
    }

    public void run() {
        view.showBooks("Вихідний масив книг", model.getBooks());

        while (!inputEnded) {
            view.showMenu();
            int choice = readNumber(0, 6);
            if (inputEnded) {
                break;
            }

            switch (choice) {
                case 1:
                    searchByAuthor();
                    break;
                case 2:
                    searchByPublisher();
                    break;
                case 3:
                    searchAfterYear();
                    break;
                case 4:
                    sortByPublisher();
                    break;
                case 5:
                    saveToFile();
                    break;
                case 6:
                    loadFromFile();
                    break;
                case 0:
                    view.showMessage("Роботу програми завершено.");
                    return;
            }
        }
        view.showMessage("\nВведення закінчилось, програму закрито.");
    }

    private int readNumber(int min, int max) {
        while (true) {
            String input = view.readLine();

            if (input == null) {
                inputEnded = true;
                return -1;
            }

            try {
                int number = Integer.parseInt(input.trim());

                if (number >= min && number <= max) {
                    return number;
                }

                view.showMessage("Число має бути від " + min + " до " + max);

            } catch (NumberFormatException e) {
                view.showMessage("Введіть ціле число");
            }

            view.showPrompt("Спробуйте ще раз: ");
        }
    }

    private String readText(String prompt) {
        view.showPrompt(prompt);
        while (true) {
            String input = view.readLine();
            if (input == null) {
                inputEnded = true;
                return null;
            }
            if (Book.isValidText(input)) {
                return input.trim();
            }
            view.showPrompt("Значення не може бути порожнім. Спробуйте ще раз: ");
        }
    }
    private boolean hasBooks() {
        if (model.isEmpty()) {
            view.showMessage("Масив книг порожній, обробляти нічого.");
            return false;
        }
        return true;
    }

    private void searchByAuthor() {
        if (!hasBooks()) {
            return;
        }
        String author = readText("Введіть автора: ");
        if (author != null) {
            view.showBooks("Книги автора \"" + author + "\"", model.findByAuthor(author));
        }
    }

    private void searchByPublisher() {
        if (!hasBooks()) {
            return;
        }
        String publisher = readText("Введіть видавництво: ");
        if (publisher != null) {
            view.showBooks("Книги видавництва \"" + publisher + "\"", model.findByPublisher(publisher));
        }
    }

    private void searchAfterYear() {
        if (!hasBooks()) {
            return;
        }
        view.showPrompt("Введіть рік (від 1 до " + Book.currentYear() + "): ");
        int year = readNumber(1, Book.currentYear());
        if (inputEnded) {
            return;
        }
        view.showBooks("Книги, видані пізніше " + year + " року", model.findAfterYear(year));
    }

    private void sortByPublisher() {
        if (!hasBooks()) {
            return;
        }
        view.showBooks("Книги, відсортовані за видавництвом", model.sortByPublisher());
    }

    private void saveToFile() {
        if (!hasBooks()) {
            return;
        }

        String path = readText("Введіть шлях до файлу: ");
        if (path == null) {
            return;
        }
        try {
            fileManager.save(model.getBooks(), path);
            view.showMessage("Книги збережено");
        } catch (IOException e) {
            view.showMessage("Помилка запису: " + e.getMessage());
        }
    }

    private void loadFromFile() {
        String path = readText("Введіть шлях до файлу: ");
        if (path == null) {
            return;
        }
        try {
            Book[] books = fileManager.load(path);
            model.setBooks(books);
            view.showBooks("Завантажені книги", model.getBooks());
        } catch (IOException | ClassNotFoundException | ClassCastException e) {
            view.showMessage("Помилка читання: " + e.getMessage());
        }
    }
}
