package code;

import java.io.*;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class TaskManager {

    private List<Task> tasks;

    public TaskManager() {
        tasks = new ArrayList<>();
        try {
            tasks.addAll(loadTasksFromFile("tasks.txt"));
        } catch (IOException e) {
            System.out.print("No tasks loaded from file.");
        }
    }

    public void createTask(String taskName, String category, Date dueDate) {
        Task newTask = new Task(taskName, category, dueDate);
        tasks.add(newTask);
    }

    public List<Task> getAllTasks() {
        return new ArrayList<>(tasks);  // Return a copy of the tasks list
    }

    public void deleteTask(Task taskToRemove) {
        tasks.remove(taskToRemove);
        try {
            saveTasks();  // Automatically save tasks after a deletion
        } catch (IOException e) {
            System.err.println("Problem saving tasks after deletion.");
        }
    }

    // Consolidate file writing inside TaskManager for encapsulation
    public void saveTasks() throws IOException {
        writeTasksToFile(tasks, "tasks.txt");
    }

    public static List<Task> loadTasksFromFile(String fileName) throws IOException {
        List<Task> tasks = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] details = line.split("@@@");
                if (details.length == 3) {
                    String name = details[0];
                    String category = details[1];
                    Date dueDate = new Date(details[2]);
                    tasks.add(new Task(name, category, dueDate));
                }
            }
        } catch (FileNotFoundException e) {
            System.err.println("The file was not found: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("An error occurred while reading the file: " + e.getMessage());
        }
        return tasks;
    }

    public static void writeTasksToFile(List<Task> tasks, String fileName) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for (Task task : tasks) {
                writer.write(task.getTaskName() + "@@@" + task.getCategory() + "@@@" + task.getStringDueDate());
                writer.newLine();
            }
            writer.flush();
        } catch (IOException e) {
            System.err.println("An error occurred while writing to the file: " + e.getMessage());
        }
    }

    public static class Task {
        private String taskName;
        private String category;
        private Date dueDate;

        public Task(String taskName, String category, Date dueDate) {
            this.taskName = taskName;
            this.category = category;
            this.dueDate = dueDate;
        }

        public String getTaskName() {
            return this.taskName;
        }

        public String getCategory() {
            return this.category;
        }

        public String getOutputDueDate() {
            return this.dueDate.toOutputDate();
        }

        public String getStringDueDate() {
            return this.dueDate.toString();
        }

        public Calendar getCalDate() {
            return this.dueDate.getCalendarDate();
        }

        public String getTask() {
            return getTaskName() + "@@@" + getCategory() + "@@@" + getStringDueDate();
        }
    }
}

