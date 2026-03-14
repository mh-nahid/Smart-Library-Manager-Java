import java.util.List;
import java.util.Scanner;
import java.io.File;

public class App {
    private static final String SAVE_FILE = "library.dat";

    public static void main(String[] args) {
        System.out.println("==== Welcome To Smart Library Manager ====");
        Scanner sc = new Scanner(System.in);
        Library lib = null;

        // Load library if exists
        try {
            File f = new File(SAVE_FILE);
            if (f.exists()) {
                lib = FileManager.loadLibrary(SAVE_FILE);
                System.out.println("Library data loaded from " + SAVE_FILE);
            } else {
                lib = new Library();
                System.out.println("New library created.");
            }
        } catch (Exception e) {
            System.out.println("Failed to load saved library: " + e.getMessage());
            lib = new Library();
        }

        boolean running = true;
        while (running) {
            try {
                showMenu();
                System.out.print("Choose option: ");
                int opt = Integer.parseInt(sc.nextLine().trim());
                switch (opt) {
                    case 1:
                        addSampleBooks(lib, sc);
                        break;
                    case 2:
                        addUser(lib, sc);
                        break;
                    case 3:
                        issueBook(lib, sc);
                        break;
                    case 4:
                        returnBook(lib, sc);
                        break;
                    case 5:
                        listBooks(lib);
                        break;
                    case 6:
                        listUsers(lib);
                        break;
                    case 7:
                        searchBook(lib, sc);
                        break;
                    case 8:
                        saveAndExit(lib);
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid option.");
                }
            } catch (NumberFormatException nfe) {
                System.out.println("Input error: please enter numeric choices.");
            } catch (Exception ex) {
                // Global exception catch to demonstrate handling
                System.out.println("Error: " + ex.getMessage());
            }
            System.out.println();
        }

        sc.close();
    }

    private static void showMenu() {
        System.out.println("1. Add sample books");
        System.out.println("2. Add user");
        System.out.println("3. Issue book");
        System.out.println("4. Return book");
        System.out.println("5. Show all books");
        System.out.println("6. Show all users");
        System.out.println("7. Search books");
        System.out.println("8. Save & Exit");
    }

    private static void addSampleBooks(Library lib, Scanner sc) {
        // Add some sample books
        lib.addBook(new Book(101, "Introduction to Java", "Herbert Schildt"));
        lib.addBook(new Book(102, "Discrete Mathematics", "Kamat"));
        lib.addBook(new Book(103, "Data Structures", "Goodrich"));
        lib.addBook(new Book(104, "Operating System", "Tanenbaum"));
        System.out.println("Sample books added.");
    }

    private static void addUser(Library lib, Scanner sc) {
        System.out.print("Enter user type (student/teacher): ");
        String type = sc.nextLine().trim().toLowerCase();
        System.out.print("ID: ");
        String id = sc.nextLine().trim();
        System.out.print("Name: ");
        String name = sc.nextLine().trim();
        System.out.print("Email: ");
        String email = sc.nextLine().trim();

        if (type.equals("student")) {
            System.out.print("Department: ");
            String dept = sc.nextLine().trim();
            System.out.print("Year: ");
            int year = Integer.parseInt(sc.nextLine().trim());
            StudentUser s = new StudentUser(id, name, email, dept, year);
            lib.addUser(s);
            System.out.println("Student added.");
        } else if (type.equals("teacher")) {
            System.out.print("Designation: ");
            String des = sc.nextLine().trim();
            System.out.print("Department: ");
            String dept = sc.nextLine().trim();
            TeacherUser t = new TeacherUser(id, name, email, des, dept);
            lib.addUser(t);
            System.out.println("Teacher added.");
        } else {
            System.out.println("Unknown user type.");
        }
    }

    private static void issueBook(Library lib, Scanner sc) {
        try {
            System.out.print("Enter Book ID to issue: ");
            int bid = Integer.parseInt(sc.nextLine().trim());
            System.out.print("Enter User ID: ");
            String uid = sc.nextLine().trim();
            lib.issueBook(bid, uid);
        } catch (Exception e) {
            System.out.println("Issue failed: " + e.getMessage());
        }
    }

    private static void returnBook(Library lib, Scanner sc) {
        try {
            System.out.print("Enter Book ID to return: ");
            int bid = Integer.parseInt(sc.nextLine().trim());
            System.out.print("Enter User ID: ");
            String uid = sc.nextLine().trim();
            lib.returnBook(bid, uid);
        } catch (Exception e) {
            System.out.println("Return failed: " + e.getMessage());
        }
    }

    private static void listBooks(Library lib) {
        List<Book> books = lib.getAllBooks();
        if (books.isEmpty()) {
            System.out.println("No books in library.");
            return;
        }
        for (Book b : books) {
            b.showInfo();
        }
    }

    private static void listUsers(Library lib) {
        List<User> users = lib.getAllUsers();
        if (users.isEmpty()) {
            System.out.println("No users registered.");
            return;
        }
        for (User u : users) {
            u.showInfo();
            System.out.println("--------------------");
        }
    }

    private static void searchBook(Library lib, Scanner sc) {
        System.out.print("Enter title or author keyword: ");
        String q = sc.nextLine().trim();
        List<Book> res = lib.searchBooks(q);
        if (res.isEmpty()) {
            System.out.println("No matches.");
        } else {
            System.out.println("Matches:");
            for (Book b : res) b.showInfo();
        }
    }
    private static void saveAndExit(Library lib) {
        try {
            FileManager.saveLibrary(lib, SAVE_FILE);
            System.out.println("Library saved to " + SAVE_FILE);
        } catch (Exception e) {
            System.out.println("Save failed: " + e.getMessage());
        }
        System.out.println("Exiting. Goodbye!");
    }
}















