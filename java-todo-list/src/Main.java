import java.util.List;
import java.util.Scanner;

/**
 * Command-line to-do list app.
 * Run it, then pick an option from the menu.
 */
public class Main {
    public static void main(String[] args) {
        TaskManager manager = new TaskManager("tasks.txt");
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Java To-Do List ===");

        while (true) {
            System.out.println();
            System.out.println("1. View tasks");
            System.out.println("2. Add a task");
            System.out.println("3. Mark a task as done");
            System.out.println("4. Delete a task");
            System.out.println("5. Quit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    showTasks(manager.getTasks());
                    break;
                case "2":
                    System.out.print("What do you need to do? ");
                    String description = scanner.nextLine().trim();
                    if (description.isEmpty()) {
                        System.out.println("A task can't be empty.");
                    } else {
                        manager.addTask(description);
                        System.out.println("Added!");
                    }
                    break;
                case "3":
                    showTasks(manager.getTasks());
                    int doneNumber = askForNumber(scanner, "Task number to mark done: ");
                    if (manager.completeTask(doneNumber)) {
                        System.out.println("Nice work!");
                    } else {
                        System.out.println("No task with that number.");
                    }
                    break;
                case "4":
                    showTasks(manager.getTasks());
                    int deleteNumber = askForNumber(scanner, "Task number to delete: ");
                    if (manager.deleteTask(deleteNumber)) {
                        System.out.println("Deleted.");
                    } else {
                        System.out.println("No task with that number.");
                    }
                    break;
                case "5":
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Please enter a number from 1 to 5.");
            }
        }
    }

    private static void showTasks(List<Task> tasks) {
        if (tasks.isEmpty()) {
            System.out.println("You have no tasks. Enjoy your day!");
            return;
        }
        System.out.println("Your tasks:");
        for (int i = 0; i < tasks.size(); i++) {
            System.out.println((i + 1) + ". " + tasks.get(i));
        }
    }

    /** Asks for a number and returns -1 if the user didn't type a valid one. */
    private static int askForNumber(Scanner scanner, String prompt) {
        System.out.print(prompt);
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
