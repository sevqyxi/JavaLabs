package task2;

import java.io.FileNotFoundException;
import java.io.IOException;

public class BookController {

    private final BookModel model;
    private final BookView view;
    private final BookFileManager fileManager = new BookFileManager();

    // Стає true, коли користувач закрив введення (Ctrl+D), тоді програма завершується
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

    // Читає ціле число від min до max. Поки введення некоректне, просить повторити.
    private int readNumber(int min, int max) {
        while (true) {
            String input = view.readLine();
            if (input == null) {
                inputEnded = true;
                return -1;
            }

            String text = input.trim();
            if (text.isEmpty()) {
                view.showMessage("Ви нічого не ввели.");
            } else {
                try {
                    int number = Integer.parseInt(text);
                    if (number >= min && number <= max) {
                        return number;
                    }
                    view.showMessage("Варіанту " + number + " немає. Потрібне число від " + min + " до " + max + ".");
                } catch (NumberFormatException e) {
                    if (text.matches("[+-]?\\d+")) {
                        view.showMessage("Занадто велике число.");
                    } else {
                        view.showMessage("\"" + text + "\" не є цілим числом.");
                    }
                }
            }
            view.showPrompt("Спробуйте ще раз: ");
        }
    }

    // Читає непорожній рядок. Поки рядок порожній, просить повторити.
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
        String path = readText("Введіть шлях та ім'я файлу для збереження: ");
        if (path == null) {
            return;
        }
        try {
            fileManager.save(model.getBooks(), path);
            view.showMessage("Книги збережено у файл: " + path);
        } catch (FileNotFoundException e) {
            // Наприклад, вказаної папки не існує
            view.showMessage("Неможливо створити файл за шляхом: " + path);
        } catch (IOException e) {
            view.showMessage("Помилка запису у файл: " + e.getMessage());
        }
    }

    private void loadFromFile() {
        String path = readText("Введіть шлях та ім'я файлу для читання: ");
        if (path == null) {
            return;
        }
        try {
            Book[] books = fileManager.load(path);
            model.setBooks(books);
            view.showBooks("Книги, прочитані з файлу", model.getBooks());
        } catch (FileNotFoundException e) {
            view.showMessage("Файл не знайдено: " + path);
        } catch (IOException | ClassNotFoundException | ClassCastException e) {
            view.showMessage("Файл пошкоджено або він не містить збережених книг.");
        }
    }
}
