import java.io.*;

public class StorageHandler {

    final private String standartAccessName = "standartStorage.txt";
    final private String standartPath = "data\\standartStorage.txt";

    public static Graph loadFromFile(String filename) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            return (Graph) ois.readObject();
        }
    }

    public static void saveToFile(String filename, Graph graph) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(graph);
        }
    }
}
