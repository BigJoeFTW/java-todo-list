/**
 * A single task in the to-do list.
 * Each task has a description and a done / not done status.
 */
public class Task {
    private String description;
    private boolean done;

    public Task(String description) {
        this(description, false);
    }

    public Task(String description, boolean done) {
        this.description = description;
        this.done = done;
    }

    public String getDescription() {
        return description;
    }

    public boolean isDone() {
        return done;
    }

    public void markDone() {
        done = true;
    }

    /** Turns the task into one line of text so it can be saved to a file. */
    public String toFileLine() {
        return (done ? "1" : "0") + "|" + description;
    }

    /** Rebuilds a task from a line that was saved with toFileLine(). */
    public static Task fromFileLine(String line) {
        boolean done = line.startsWith("1");
        String description = line.substring(2);
        return new Task(description, done);
    }

    @Override
    public String toString() {
        return (done ? "[x] " : "[ ] ") + description;
    }
}
