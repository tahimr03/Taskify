package code;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import java.io.IOException;

public class AddDeleteController {

    @FXML
    private TextField nameBar;
    @FXML
    private ComboBox<String> catBar;
    @FXML
    private TextField dateBar;
    @FXML
    private Label nameError;
    @FXML
    private Label catError;
    @FXML
    private Label dateError;

    private TaskManager myTask;
    private MainController mainController;

    public AddDeleteController(TaskManager myTask, MainController mainController) {
        this.myTask = myTask;
        this.mainController = mainController;
    }

    @FXML
    private void handleAdd(ActionEvent event) {
        String name = nameBar.getText();
        String category = catBar.getValue();
        String date = dateBar.getText();

        boolean hasError = false;
        if (!isGoodName(name)) {
            nameError.setText("Invalid name. No '@@@' allowed.");
            hasError = true;
        } else {
            nameError.setText("");
        }

        if (!isGoodName(category)) {
            catError.setText("Invalid category. No '@@@' allowed.");
            hasError = true;
        } else {
            catError.setText("");
        }

        try {
            if (!isGoodDate(date)) {
                dateError.setText("Invalid date. Format YYYY-MM-DD.");
                hasError = true;
            } else {
                dateError.setText("");
            }
        } catch (Exception e) {
            dateError.setText("Date entered is not real.");
            hasError = true;
        }

        if (!hasError) {
            Date dueDate = new Date(date);
            myTask.createTask(name, category, dueDate);
            try {
                myTask.saveTasks();
                mainController.refreshTaskDisplay();
                ((Stage) ((Node) event.getSource()).getScene().getWindow()).close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    private boolean isGoodName(String input) {
        return input != null && !input.contains("@@@") && !input.isBlank();
    }

    private boolean isGoodDate(String date) {
        if (!Date.isGoodInputDate(date)) {
            return false;
        }
        Date dueDate = new Date(date);
        return !Date.isOverdue(dueDate.getCalendarDate()) && Date.isRealDate(dueDate.getCalendarDate());
    }

    @FXML
    private void handleCancel(ActionEvent event) {
        ((Stage) ((Node) event.getSource()).getScene().getWindow()).close();
    }
}
