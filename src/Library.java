import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

// Simple, readable Library class
public class Library implements Serializable {

    private static final long serialVersionUID = 1L;

    private List<Book> books;              
    private HashMap<String, User> users;    

    public Library() {
        books = new ArrayList<>();
        users = new HashMap<>();
    }

    public void addBook(Book b) {
        books.add(b);
    }

    // bookId 
    public Book findBookById(int id) throws Exception {
        for (Book b : books) {
            if (b.matches(id)) {
                return b;
            }
        }
        throw new Exception("Book not found (ID: " + id + ")");
    }

    
    public List<Book> searchBooks(String text) {
        List<Book> result = new ArrayList<>();
        for (Book b : books) {
            if (b.matches(text)) {
                result.add(b);
            }
        }
        return result;
    }
   
    public List<Book> getAllBooks() {
        return books;
    }

    public void addUser(User u) {
        users.put(u.getId(), u);
    }

    public User findUserById(String id) throws Exception {
        User u = users.get(id);
        if (u == null) {
            throw new Exception("User not found (ID: " + id + ")");
        }
        return u;
    }

    public List<User> getAllUsers() {
        return new ArrayList<>(users.values());
    }

    public void issueBook(int bookId, String userId) throws Exception {

        Book book = findBookById(bookId);
        User user = findUserById(userId);

        if (!book.isAvailable()) {
            throw new Exception("This book is already issued.");
        }

        book.borrowBook(userId);
        System.out.println("Issued: " + book.getTitle() + " → " + user.getName());
    }

    
    public void returnBook(int bookId, String userId) throws Exception {

        Book book = findBookById(bookId);
        User user = findUserById(userId);

        if (book.isAvailable()) {
            throw new Exception("This book is already returned.");
        }

        book.returnBook(userId);
        System.out.println("Returned: " + book.getTitle() + " ← " + user.getName());
    }
}

