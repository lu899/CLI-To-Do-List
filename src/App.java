import java.util.*;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("o(*￣▽￣*)o To-Do List");
        Scanner scanner = new Scanner(System.in);

        ToDoList myToDoList = new ToDoList();
        boolean isRunning = true;

        while (isRunning) {
            System.out.println("\n1. Add Task");
            System.out.println("2. View all Tasks");
            System.out.println("3. Mark Task as Complete");
            System.out.println("4. Delete Task");
            System.out.println("5. Exit");

            System.out.print("\nWhat's Your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> myToDoList.addTask(scanner);
                case 2 -> myToDoList.viewTasks();
                case 3 -> myToDoList.markComplete(scanner);
                case 4 -> myToDoList.deleteTask(scanner);
                case 5 -> isRunning = false;
                default -> System.out.println("Wrong choice try again!!");
            }
        }
        scanner.close();
    }
}
