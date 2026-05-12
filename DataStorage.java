import java.io.*;
import java.util.ArrayList;
import java.util.List;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

public class DataStorage {
    private static final String FILE_NAME = "students_data.json";
    private final Gson gson;

    public DataStorage() {
        this.gson = new GsonBuilder().setPrettyPrinting().create();
    }

    public void saveStudents(List<Student> students) {
        try (FileWriter writer = new FileWriter(FILE_NAME)) {
            gson.toJson(students, writer);
            System.out.println("💾 Data saved successfully.");
        } catch (IOException e) {
            System.err.println("❌ Error saving data: " + e.getMessage());
        }
    }

    public List<Student> loadStudents() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return new ArrayList<>();
        }

        try (FileReader reader = new FileReader(file)) {
            List<Student> students = gson.fromJson(reader, new TypeToken<List<Student>>(){}.getType());
            return students != null ? students : new ArrayList<>();
        } catch (IOException e) {
            System.err.println("❌ Error loading data: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}