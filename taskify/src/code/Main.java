package code;
//
//import java.io.IOException;
//import java.util.*;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    TaskManager myTasks;

    public Main() {myTasks = new TaskManager(); }

    @Override
    public void start(Stage primaryStage) throws Exception {
        TaskManager taskManager = new TaskManager();  // Load tasks
        FXMLLoader loader = new FXMLLoader(getClass().getResource("MainScreen.fxml"));
        MainController controller = new MainController(taskManager);
        loader.setController(controller);
        Parent root = loader.load();
        primaryStage.setScene(new Scene(root));
        primaryStage.show();
        controller.refreshTaskDisplay();  // Refresh display after showing stage
    }

    public static void main(String[] args) {
        launch(args);
    }
}