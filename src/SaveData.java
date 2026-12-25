import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

public class SaveData {
    public static void saveManager(ManagerMain manager, String filename) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(manager);
            System.out.println("Data saved successfully to: " + filename);
        } catch (Exception e) {
            System.out.println("Error during save: " + e.getMessage());
        }
    }
}