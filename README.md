# 📚 Smart Library Manager

Smart Library Manager is a comprehensive, console-based Java application designed to manage library operations efficiently. It leverages core Object-Oriented Programming (OOP) principles, custom exception handling, and persistent data storage through file serialization.

---

## 🚀 Key Features

* **Diverse User Management**: Supports multiple user types (Students and Teachers) using inheritance and polymorphism.
* **Comprehensive Book Inventory**: Allows adding, searching, and listing books with detailed metadata such as ID, Title, and Author.
* **Transaction System**: Seamlessly handles book issuance and returns, maintaining a real-time availability status.
* **Data Persistence**: Automatically saves the entire library state to a binary file (`library.dat`) and reloads it upon startup to ensure no data loss.
* **Robust Error Handling**: Implements custom exceptions to handle scenarios like missing books or unavailable items gracefully.
* **Borrowing History**: Each book tracks its history of borrowers.

## 🛠️ Technology Stack

* **Language**: Java
* **OOP Concepts**: Inheritance, Abstraction, Polymorphism, and Encapsulation.
* **Data Structures**: `ArrayList` for dynamic lists and `HashMap` for efficient user lookups by ID.
* **Persistence**: Java Object Serialization for binary data storage.

## 📁 Project Structure

* `App.java`: The main entry point containing the menu-driven user interface.
* `Library.java`: The core controller that manages book and user collections.
* `Book.java`: Represents a book entity and implements the `Borrowable` interface.
* `User.java`: Abstract base class for all library members.
* `StudentUser.java` / `TeacherUser.java`: Specialized user types with specific attributes.
* `FileManager.java`: Handles saving and loading the library state to/from disk.
* `Borrowable.java`: Interface defining the contract for borrowable items.

## 💻 Installation & Usage

### Prerequisites
* Java Development Kit (JDK) installed.

### Steps to Run
1.  **Clone or Download** all the `.java` files into a single directory.
2.  **Compile** the project using the terminal:
    ```bash
    javac *.java
    ```
3.  **Run** the application:
    ```bash
    java App
    ```

## 👤 Author
* **Name**: MH Nahid
* **Contact**: [Send an Email](mailto:mokbulhasannahid@gmail.com)