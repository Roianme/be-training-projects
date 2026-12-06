import java.util.Date;

public class Main {
    int id = 0;
    String description;
    final String[] status = { "to-do", "in-progress", "done" };
    Date createdAt;
    Date updatedAt;

    public static void main(String[] args) {
        String command = args[0];

        switch (command) {
            case "add":
                // code to add a task
                System.out.println("Adding a new task...");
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
        // code to add a task

    }
}