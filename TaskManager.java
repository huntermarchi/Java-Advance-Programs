import java.util.Scanner;

public class TaskManager {
    static String[] tasks = new String[50];
    static boolean[] done = new boolean[50];
    static int count = 0;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        System.out.println("🌟 Simple Task Manager (Hacktoberfest Edition)");
        do {
            System.out.println("\nMenu:");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Mark Task as Completed");
            System.out.println("4. Delete Task");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // clear newline

            switch (choice) {
                case 1 -> addTask();
                case 2 -> viewTasks();
                case 3 -> markCompleted();
                case 4 -> deleteTask();
                case 5 -> System.out.println("Goodbye! 👋");
                default -> System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 5);
    }

    static void addTask() {
        if (count >= tasks.length) {
            System.out.println("Task list full! ❌");
            return;
        }
        System.out.print("Enter task name: ");
        tasks[count] = sc.nextLine();
        done[count] = false;
        count++;
        System.out.println("✅ Task added successfully!");
    }

    static void viewTasks() {
        if (count == 0) {
            System.out.println("No tasks available!");
            return;
        }
        System.out.println("\n📋 Your Tasks:");
        for (int i = 0; i < count; i++) {
            String status = done[i] ? "✅ Completed" : "❌ Pending";
            System.out.println((i + 1) + ". " + tasks[i] + " - " + status);
        }
    }

    static void markCompleted() {
        viewTasks();
        if (count == 0) return;
        System.out.print("Enter task number to mark as completed: ");
        int num = sc.nextInt();
        if (num < 1 || num > count) {
            System.out.println("Invalid task number!");
            return;
        }
        done[num - 1] = true;
        System.out.println("🎯 Task marked as completed!");
    }

    static void deleteTask() {
        viewTasks();
        if (count == 0) return;
        System.out.print("Enter task number to delete: ");
        int num = sc.nextInt();
        if (num < 1 || num > count) {
            System.out.println("Invalid task number!");
            return;
        }
        for (int i = num - 1; i < count - 1; i++) {
            tasks[i] = tasks[i + 1];
            done[i] = done[i + 1];
        }
        count--;
        System.out.println("🗑️ Task deleted successfully!");
    }
}
