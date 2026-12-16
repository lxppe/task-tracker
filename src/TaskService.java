import java.io.IOException;
import java.util.ArrayList;

public class TaskService {

    private final TaskRepository repository = new TaskRepository();
    private ArrayList<Task> tasks = new ArrayList<>();
    private int nextId = 1;

    public TaskService() {
        try {
            repository.initializeFile();
            tasks = repository.loadTasks();

            nextId = tasks.stream()
                    .mapToInt(Task::getId)
                    .max()
                    .orElse(0) + 1;

        } catch (IOException ex) {
            throw new RuntimeException("Error loading tasks.", ex);
        }
    }

    public void addTask(String description) throws IOException {
        if (description == null || description.isBlank()) {
            System.out.println("Task description cannot be empty!");
            return;
        }

        Task task = new Task(nextId, description, TaskStatus.PENDING);
        tasks.add(task);
        nextId++;

        repository.saveTasks(tasks);
        System.out.println("Task added successfully!");
    }

    public void listTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks found.");
            return;
        }

        for (Task task : tasks) {
            System.out.println("ID: " + task.getId());
            System.out.println("Description: " + task.getDescription());
            System.out.println("Status: " + task.getStatus());
            System.out.println("----------------------");
        }
    }

    public Task findById(int id) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                return task;
            }
        }
        return null;
    }

    public void updateStatus(int id, TaskStatus newStatus) throws IOException {
        if (newStatus == null) {
            System.out.println("Invalid status!");
            return;
        }

        Task task = findById(id);

        if (task != null) {
            task.setStatus(newStatus);
            repository.saveTasks(tasks);
            System.out.println("Task updated successfully!");
        } else {
            System.out.println("Task not found!");
        }
    }

    public void removeTask(int id) throws IOException {
        Task task = findById(id);

        if (task != null) {
            tasks.remove(task);
            repository.saveTasks(tasks);
            System.out.println("Task removed successfully!");
        } else {
            System.out.println("Task not found!");
        }
    }
}