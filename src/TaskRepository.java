import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;

import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.Files;
import java.util.ArrayList;

public class TaskRepository {

    private final Gson gson = new Gson();
    private final Path filePath = Paths.get("tasks.json");

    public void initializeFile() throws IOException {
        if (Files.notExists(filePath)) {
            Files.createFile(filePath);
        }
    }

    public ArrayList<Task> loadTasks() throws IOException {
        String fileContent = Files.readString(filePath);

        if (fileContent.isBlank()) {
            return new ArrayList<>();
        }

        try {
            Type listType = new TypeToken<ArrayList<Task>>() {}.getType();

            ArrayList<Task> tasks = gson.fromJson(fileContent, listType);

            return tasks != null ? tasks : new ArrayList<>();

        } catch (JsonSyntaxException e) {
            throw new IOException("Invalid JSON file!", e);
        }
    }

    public void saveTasks(ArrayList<Task> tasks) throws IOException {
        String json = gson.toJson(tasks);
        Files.writeString(filePath, json);
    }
}