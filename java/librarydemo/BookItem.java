package librarydemo;

public class BookItem {
    private final String isbn;
    private final String title;
    private final String author;
    private boolean borrowed;

    public BookItem(String isbn, String title, String author) {
        if (isbn == null || isbn.trim().isEmpty()) {
            throw new IllegalArgumentException("ISBN is required.");
        }
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Book title is required.");
        }
        if (author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("Author is required.");
        }
        this.isbn = isbn.trim();
        this.title = title.trim();
        this.author = author.trim();
        this.borrowed = false;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isBorrowed() {
        return borrowed;
    }

    public void borrowCopy() {
        if (borrowed) {
            throw new IllegalStateException("Copy is already borrowed: " + isbn);
        }
        borrowed = true;
    }

    public void returnCopy() {
        if (!borrowed) {
            throw new IllegalStateException("Copy is already available: " + isbn);
        }
        borrowed = false;
    }

    @Override
    public String toString() {
        String state = borrowed ? "Borrowed" : "Available";
        return String.format("%s - \"%s\" by %s [%s]", isbn, title, author, state);
    }
}
