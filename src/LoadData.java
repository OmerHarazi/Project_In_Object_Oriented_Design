import java.io.FileInputStream;
import java.io.ObjectInputStream;

public class LoadData {
    public static ManagerMain loadManager(String filename) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            ManagerMain manager = (ManagerMain) ois.readObject();
            System.out.println("Data loaded successfully from: " + filename);
            return manager;
        } catch (Exception e) {
            System.out.println("Error during load: " + e.getMessage());
            return null;
        }
    }
}