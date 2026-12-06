import java.util.Date;
import java.text.SimpleDateFormat;

public class Main {
    int id = 0;
    String description;
    final String[] status = { "to-do", "in-progress", "done" };
    // Date createdAt;
    Date updatedAt;

    public static void main(String[] args) {
        String command = args[0];

        switch (command) {
            case "add":
                // code to add a task
                addTask(args);
                break;
            case "update":
                // code to update a task
                break;
            case "delete":
                // code to delete a task
                break;
            case "mark-in-progress":
                // code to mark a task as in-progress
                break;
            case "mark-done":
                // code to mark a task as done
                break;
            default:
                System.out.println(
                        "Invalid command. Please use one of the following commands: add, update, delete, mark-in-progress, mark-done.");
                break;
        }
    }

    private static void addTask(String[] args) {
        Date createdAt = new Date();
        SimpleDateFormat fmt = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

        for (int i = 1; i < args.length; i++) {
            System.out.println("Output: Task added successfully " +
                    "(" +
                    args[i] +
                    ")." +
                    " Created at: " +
                    fmt.format(createdAt));
        }
        // code to add a task
    }
}