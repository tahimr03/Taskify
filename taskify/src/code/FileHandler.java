package code;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileHandler {

    // Method to read tasks from a file
    public static List<TaskManager.Task> loadTasksFromFile(String fileName) throws IOException {
        List<TaskManager.Task> tasks = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] details = line.split("@@@");
                if (details.length == 3) {
                    // The order is Name, Category, Due Date
                    String name = details[0];
                    String category = details[1];
                    Date dueDate = new Date(details[2]);
                    tasks.add(new TaskManager.Task(name, category, dueDate));
                }
            }
        } catch (FileNotFoundException e) {
            System.err.println("The file was not found: " + e.getMessage());
            // Consider creating the file or informing the user, depending on your application's needs
        } catch (IOException e) {
            System.err.println("An error occurred while reading the file: " + e.getMessage());

        }
        return tasks;
    }

    // Method to write tasks to a file
    public static void writeTasksToFile(List<TaskManager.Task> tasks, String fileName) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for (TaskManager.Task task : tasks) {
                writer.write(task.getTaskName() + "@@@" + task.getCategory() + "@@@" + task.getStringDueDate());
                writer.newLine();
            }
            writer.flush();
        } catch (IOException e) {
            System.err.println("An error occurred while writing to the file: " + e.getMessage());

        }
    }
}

