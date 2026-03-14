import java.util.ArrayList;
import java.util.List;

// IMPLEMENT SERIALIZABLE
public class Book implements Borrowable, java.io.Serializable {

    // Adding serialVersionUID
    private static final long serialVersionUID = 1L; 
    private int bookId;
    private String title;
    private String author;
    private boolean available;
    private List<String> borrowers; // who borrowed the book (history)

    public Book(int bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.available = true; // book starts as available
        this.borrowers = new ArrayList<>();
    }

    // Getters and Setters (Encapsulation)
    public int getBookId() {
        return bookId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public boolean isAvailable() {
        return available;
    }

    public List<String> getBorrowers() {
        return borrowers;
    }

    // Borrowable interface methods
    @Override
    public boolean borrowBook(String userId) throws Exception {
        if (!available) {
            throw new Exception("Book is not available right now.");
        }

        available = false;
        borrowers.add(userId); // store user ID in history
        return true;
    }

    @Override
    public boolean returnBook(String userId) throws Exception {
        if (available) {
            throw new Exception("This book is already marked as returned.");
        }

        available = true;
        return true;
    }

    // Method Overloading 
    public boolean matches(String keyword) {
        keyword = keyword.toLowerCase();
        return title.toLowerCase().contains(keyword) 
                || author.toLowerCase().contains(keyword);
    }

    public boolean matches(int id) {
        return this.bookId == id;
    }

    // Display book info cleanly
    public void showInfo() {
        System.out.println("Book Information:");
        System.out.println("ID        : " + bookId);
        System.out.println("Title     : " + title);
        System.out.println("Author    : " + author);
        System.out.println("Available : " + (available ? "Yes" : "No"));
    }
}