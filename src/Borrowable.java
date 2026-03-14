public interface Borrowable {
    boolean borrowBook(String userId) throws Exception;
    boolean returnBook(String userId) throws Exception;
}
