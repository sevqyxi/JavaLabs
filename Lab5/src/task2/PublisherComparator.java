package task2;

import java.util.Comparator;

public class PublisherComparator implements Comparator<Book> {

    @Override
    public int compare(Book first, Book second) {
        int result = first.getPublisher().compareToIgnoreCase(second.getPublisher());
        if (result == 0) {
            result = first.getTitle().compareToIgnoreCase(second.getTitle());
        }
        return result;
    }
}