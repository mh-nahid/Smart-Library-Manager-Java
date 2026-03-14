import java.io.*;
import java.util.List;

public class FileManager {

    // Generic method to save any List<T>
    public static <T> void saveList(List<T> list, String filename) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(list);
        }
    }

    // Generic method to load list back (unchecked cast)
    @SuppressWarnings("unchecked")
    public static <T> List<T> loadList(String filename) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            return (List<T>) ois.readObject();
        }
    }

    // Save whole library object
    public static void saveLibrary(Library lib, String filename) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(lib);
        }
    }

    public static Library loadLibrary(String filename) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            return (Library) ois.readObject();
        }
    }
}
