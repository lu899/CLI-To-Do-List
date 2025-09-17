import java.util.*;
import java.io.*;

public class TasksCSV {
    public static void saveTask(List<Task> tasks, String filename){
        try (FileWriter writer = new FileWriter(filename)) {
            for (Task task : tasks) {
                writer.write(task.getId() + "," + task.getDescripton() + "," + task.getStatus() + '\n');
            }
        } catch (IOException e) {
            System.out.println("Failed to save Task!!");
        }
    }

    public static List<Task> loadTasks(String filename){
        List<Task> myTasks = new ArrayList<>();
        File file = new File(filename);
        if (!file.exists()) {
            // File does not exist, return empty list
            return myTasks;
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 3) {
                    Task t = new Task(Integer.parseInt(data[0]), data[1]);
                    if (t.getStatus() != Boolean.parseBoolean(data[2])) {
                        t.setCompleted();
                    }
                    myTasks.add(t);
                }
            }
        } catch (IOException e) {
            System.out.println("Couldn't load Tasks: " + e.getMessage());
        }
        return myTasks;
    }
}
