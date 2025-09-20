import java.util.*;
import javax.swing.*;

public class ToDoList {
    public static final String FILENAME = "Tasks.csv";
    private List<Task> myTasks = TasksCSV.loadTasks(FILENAME);

   public void addTask(String description){
        int id;

        if(myTasks.size() > 0){
            id = myTasks.size() + 1;
        } else {
            id = 1;
        }
        Task task = new Task(id, description);
        myTasks.add(task);
        TasksCSV.saveTask(myTasks, FILENAME);
   }

   public void markComplete(int id, JLabel tLabel){
        Task task = myTasks.get(id-1);
        task.setCompleted();
        TasksCSV.saveTask(myTasks, FILENAME);
        tLabel.setText("<html><s>" + tLabel.getText() + "</s></html>");
   }

   public void markUncomplete(int id, JLabel tLabel){
    Task t = myTasks.get(id-1);
    t.setUncompleted();
    TasksCSV.saveTask(myTasks, FILENAME);
    tLabel.setText(t.getDescripton());
   }

   public void deleteTask(int id){
    myTasks.remove(id-1);
    TasksCSV.saveTask(myTasks, FILENAME);
   }

   public void clearAll(){
    myTasks.clear();
    TasksCSV.saveTask(myTasks, FILENAME);
   }

   public List<Task> getTasks(){
    return myTasks;
   }
}
