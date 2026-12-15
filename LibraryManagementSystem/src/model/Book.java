package model;

/**
 * A Book is a LibraryItem with extra book-specific data.
 * Demonstrates INHERITANCE (extends) and POLYMORPHISM (overridden getItemDetails()).
 */
public class Book extends LibraryItem {

    private String author;
    private String genre;
    private String isbn;

    public Book(String itemId, String title, String author, String genre, String isbn, boolean isAvailable) {
        super(itemId, title, isAvailable); // call the parent constructor
        this.author = author;
        this.genre = genre;
        this.isbn = isbn;
    }

    // ---------- Getters ----------
    public String getAuthor() {
        return author;
    }

    public String getGenre() {
        return genre;
    }

    public String getIsbn() {
        return isbn;
    }

    // ---------- Setters ----------
    public void setAuthor(String author) {
        this.author = author;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    /** Polymorphism: Book provides its own version of the abstract method. */
    @Override
    public String getItemDetails() {
        return "Book ID: " + getItemId()
                + "\nTitle: " + getTitle()
                + "\nAuthor: " + author
                + "\nGenre: " + genre
                + "\nISBN: " + isbn
                + "\nStatus: " + (isAvailable() ? "Available" : "Issued");
    }
}
