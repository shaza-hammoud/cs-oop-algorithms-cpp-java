package librarydemo;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class LibrarySearchDemo {
    private final Map<String, BookItem> catalogByIsbn = new HashMap<>();

    public void addBook(BookItem book) {
        if (book == null) {
            throw new IllegalArgumentException("Book item cannot be null.");
        }
        if (catalogByIsbn.containsKey(book.getIsbn())) {
            throw new IllegalArgumentException("Duplicate ISBN: " + book.getIsbn());
        }
        catalogByIsbn.put(book.getIsbn(), book);
    }

    public BookItem findByIsbn(String isbn) {
        if (isbn == null || isbn.trim().isEmpty()) {
            return null;
        }
        return catalogByIsbn.get(isbn.trim());
    }

    public List<BookItem> searchByAuthor(String authorQuery) {
        if (authorQuery == null || authorQuery.trim().isEmpty()) {
            throw new IllegalArgumentException("Author query must not be blank.");
        }
        String needle = authorQuery.trim().toLowerCase(Locale.ROOT);
        List<BookItem> matches = new ArrayList<>();
        for (BookItem item : catalogByIsbn.values()) {
            if (item.getAuthor().toLowerCase(Locale.ROOT).contains(needle)) {
                matches.add(item);
            }
        }
        matches.sort(Comparator.comparing(BookItem::getIsbn));
        return matches;
    }

    public static void main(String[] args) {
        LibrarySearchDemo library = new LibrarySearchDemo();
        library.addBook(new BookItem("978-0132350884", "Clean Code", "Robert Martin"));
        library.addBook(new BookItem("978-0201633610", "Design Patterns", "Erich Gamma"));
        library.addBook(new BookItem("978-0134494166", "Clean Architecture", "Robert Martin"));

        BookItem first = library.findByIsbn("978-0132350884");
        if (first == null) {
            throw new AssertionError("Expected book to exist in catalog.");
        }
        first.borrowCopy();

        List<BookItem> martinBooks = library.searchByAuthor("Martin");
        if (martinBooks.size() != 2) {
            throw new AssertionError("Expected 2 books by Robert Martin.");
        }
        for (BookItem book : martinBooks) {
            System.out.println(" - " + book);
        }

        first.returnCopy();
        System.out.println("LibrarySearchDemo verification passed.");
    }
}
