import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 * Keeps the list of tasks and saves / loads them from a text file.
 */
public class TaskManager {
    private final List<Task> tasks = new ArrayList<>();
    private final Path saveFile;

    public TaskManager(String fileName) {
        this.saveFile = Paths.get(fileName);
        load();
    }

    public List<Task> getTasks() {
        return tasks;
    }

    public void addTask(String description) {
        tasks.add(new Task(description));
        save();
    }

    /** Marks a task as done. Numbers start at 1, like the list the user sees. */
    public boolean completeTask(int number) {
        if (!isValidNumber(number)) {
            return false;
        }
        tasks.get(number - 1).markDone();
        save();
        return true;
    }

    /** Deletes a task. Numbers start at 1, like the list the user sees. */
    public boolean deleteTask(int number) {
        if (!isValidNumber(number)) {
            return false;
        }
        tasks.remove(number - 1);
        save();
        return true;
    }

    private boolean isValidNumber(int number) {
        return number >= 1 && number <= tasks.size();
    }

    private void load() {
        if (!Files.exists(saveFile)) {
            return; // First run: nothing saved yet.
        }
        try {
            for (String line : Files.readAllLines(saveFile)) {
                if (line.length() >= 2) {
                    tasks.add(Task.fromFileLine(line));
                }
            }
        } catch (IOException e) {
            System.out.println("Could not load tasks: " + e.getMessage());
        }
    }

    private void save() {
        List<String> lines = new ArrayList<>();
        for (Task task : tasks) {
            lines.add(task.toFileLine());
        }
        try {
            Files.write(saveFile, lines);
        } catch (IOException e) {
            System.out.println("Could not save tasks: " + e.getMessage());
        }
    }
}
