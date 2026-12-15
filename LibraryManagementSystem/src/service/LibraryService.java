package service;

import java.util.ArrayList;
import model.Book;
import model.LibraryItem;

/**
 * Business logic layer: stores items in an ArrayList and provides CRUD operations.
 * The GUI never touches the list directly.
 */
public class LibraryService {

    private final ArrayList<LibraryItem> items = new ArrayList<>();

    /**
     * Adds a book unless an item with the same ID already exists (case-insensitive).
     * @return true if added, false if duplicate
     */
    public boolean addBook(Book book) {
        if (searchItem(book.getItemId()) != null) {
            return false; // duplicate itemId
        }
        items.add(book);
        return true;
    }

    /** Returns every item in the library. */
    public ArrayList<LibraryItem> getAllItems() {
        return items;
    }

    /**
     * Finds an item by ID, ignoring case.
     * @return the item, or null if not found
     */
    public LibraryItem searchItem(String id) {
        if (id == null) {
            return null;
        }
        for (LibraryItem item : items) {
            if (item.getItemId().equalsIgnoreCase(id.trim())) {
                return item;
            }
        }
        return null;
    }

    /**
     * Updates the details of an existing book.
     * @return true if updated, false if no such book
     */
    public boolean updateBook(String id, String title, String author, String genre, String isbn) {
        LibraryItem item = searchItem(id);
        if (item instanceof Book) {
            Book book = (Book) item;
            book.setTitle(title);
            book.setAuthor(author);
            book.setGenre(genre);
            book.setIsbn(isbn);
            return true;
        }
        return false;
    }

    /**
     * Removes an item by ID.
     * @return true if removed, false if not found
     */
    public boolean deleteItem(String id) {
        LibraryItem item = searchItem(id);
        if (item != null) {
            items.remove(item);
            return true;
        }
        return false;
    }

    /**
     * Flips availability: Available -> Issued, Issued -> Available.
     * @return true if the item existed and was toggled
     */
    public boolean toggleIssueReturn(String id) {
        LibraryItem item = searchItem(id);
        if (item != null) {
            item.setAvailable(!item.isAvailable());
            return true;
        }
        return false;
    }
}
