package model;

/**
 * Abstract base class for anything the library can lend.
 * Demonstrates ABSTRACTION (abstract method) and ENCAPSULATION (private fields + getters/setters).
 */
public abstract class LibraryItem {

    // Encapsulation: fields are private and accessed only through getters/setters
    private String itemId;
    private String title;
    private boolean isAvailable;

    /** Creates a library item. New items are normally available. */
    public LibraryItem(String itemId, String title, boolean isAvailable) {
        this.itemId = itemId;
        this.title = title;
        this.isAvailable = isAvailable;
    }

    // ---------- Getters ----------
    public String getItemId() {
        return itemId;
    }

    public String getTitle() {
        return title;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    // ---------- Setters ----------
    public void setItemId(String itemId) {
        this.itemId = itemId;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAvailable(boolean isAvailable) {
        this.isAvailable = isAvailable;
    }

    /** Abstraction: every concrete item must describe itself. */
    public abstract String getItemDetails();
}
