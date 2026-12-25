import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class FileHandler {
    private static final String FILE_NAME = "ridenest-data.dat";

    public static DataFile loadData() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return new DataFile();

        try (ObjectInputStream input = new ObjectInputStream(new FileInputStream(file))) {
            return (DataFile) input.readObject();
        } catch (Exception exception) {
            System.out.println("Could not load saved data: " + exception.getMessage());
            return new DataFile();
        }
    }

    public static void saveData(DataFile data) {
        try (ObjectOutputStream output = new ObjectOutputStream(
                new FileOutputStream(FILE_NAME))) {
            output.writeObject(data);
        } catch (Exception exception) {
            System.out.println("Could not save data: " + exception.getMessage());
        }
    }
}
