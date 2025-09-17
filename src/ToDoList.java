import java.util.*;

public class ToDoList {
    public static final String FILENAME = "Tasks.csv";
    private List<Task> myTasks = TasksCSV.loadTasks(FILENAME);

   public void addTask(Scanner scanner){
        System.out.print("Enter task description: ");
        String description = scanner.nextLine();
        int id;

        if(myTasks.size() > 0){
            id = myTasks.size() + 1;
        } else {
            id = 1;
        }
        Task task = new Task(id, description);
        myTasks.add(task);
        TasksCSV.saveTask(myTasks, FILENAME);
        System.out.println("*****Task added successfully!!*****");
   }

   public void viewTasks(){
        for(Task t : myTasks){
            System.out.println(t.toString());
        }
   }

   public void markComplete(Scanner scanner){
        viewTasks();
        System.out.print("\nEnter task id: ");

        int id = scanner.nextInt();
        scanner.nextLine();

        Task task = myTasks.get(id-1);
        task.setCompleted();
        TasksCSV.saveTask(myTasks, FILENAME);
        System.out.println("*****Task " + id + " marked completed!!*****");
   }

   public void deleteTask(Scanner scanner){
    viewTasks();
    System.out.print("\nEnter task id: ");
    int id = scanner.nextInt();
    scanner.nextLine();

    Task removedTask = myTasks.remove(id-1);
    TasksCSV.saveTask(myTasks, FILENAME);
    System.out.println(removedTask.getDescripton() + " removed Successfully!!");
   }
}
