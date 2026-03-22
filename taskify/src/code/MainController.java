package code;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import java.io.IOException;
import java.util.*;

public class MainController {

    @FXML
    private VBox tasksDisplayVBox;

    @FXML
    private Button addButton;
    @FXML
    private Button exitButton;

    private TaskManager myTasks;

    public MainController(TaskManager myTasks) {
        this.myTasks = myTasks;
    }

    @FXML
    private void handleExit(ActionEvent event) {
        try {
            TaskManager.writeTasksToFile(myTasks.getAllTasks(), "tasks.txt");
        } catch (IOException e) {
            e.printStackTrace();
        }
        Stage stage = (Stage) ((Node)(event.getSource())).getScene().getWindow();
        stage.close();
    }

    @FXML
    private void handleAddTask(ActionEvent event) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/code/AddTaskScreen.fxml"));
            AddDeleteController addController = new AddDeleteController(myTasks, this);
            fxmlLoader.setController(addController);
            Parent root = fxmlLoader.load();

            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setTitle("Add Task");
            stage.setScene(new Scene(root));
            stage.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private Map<String, List<TaskManager.Task>> categorizeTasks(List<TaskManager.Task> tasks) {
        Map<String, List<TaskManager.Task>> categorized = new HashMap<>();
        for (TaskManager.Task task : tasks) {
            categorized.computeIfAbsent(task.getCategory(), k -> new ArrayList<>()).add(task);
        }
        return categorized;
    }

    public void refreshTaskDisplay() {
        displayTasks(categorizeTasks(myTasks.getAllTasks()));
    }

    private void displayTasks(Map<String, List<TaskManager.Task>> orderedList) {
        tasksDisplayVBox.getChildren().clear();
        for (String category : orderedList.keySet()) {
            for (TaskManager.Task task : orderedList.get(category)) {
                HBox taskBox = new HBox(10);  // Use some spacing
                Label taskName = new Label(task.getTaskName());
                Label dueDate = new Label(task.getOutputDueDate());

                // Setting larger text size
                taskName.setStyle("-fx-font-size: 16px;");
                dueDate.setStyle("-fx-font-size: 16px;");

                Label categoryName = new Label("Category: " + task.getCategory());  // Display category
                categoryName.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");
                taskBox.getChildren().addAll(taskName, dueDate, categoryName);

                Button deleteButton = new Button("Delete");
                deleteButton.setStyle("-fx-background-color: salmon;");
                deleteButton.setOnAction(e -> {
                    try {
                        handleDeleteTask(task);
                    } catch (IOException ex) {
                        ex.printStackTrace();
                    }
                });

                taskBox.getChildren().addAll(deleteButton);
                tasksDisplayVBox.getChildren().add(taskBox);
            }
        }
    }

    private void handleDeleteTask(TaskManager.Task task) throws IOException {
        myTasks.deleteTask(task);
        myTasks.saveTasks();  // Save changes after deletion
        refreshTaskDisplay();  // Refresh display after deleting a task
    }
}
