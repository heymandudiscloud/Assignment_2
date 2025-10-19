package controller;

import java.io.IOException;

import au.edu.uts.ap.javafx.*;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import model.application.*;
import model.exception.UnauthorisedAccessException;


public class LoginController extends Controller<League> {

    public final League getLeague() { return model; }

    @FXML private TextField loginTf; 
    @FXML private Button loginButton;
    @FXML private Button exitButton; 

    @FXML
    private void initialize() {
        // Login button starts disabled
        loginButton.setDisable(true);

        // Listen for changes in the text field (letter or number entered)
        loginTf.textProperty().addListener(
            (observable, oldValue, newValue) -> {
                loginButton.setDisable(newValue == null || newValue.trim().isEmpty());
            }
        );
        
        // Add button functions
        loginButton.setOnAction(event -> handleLogin());
        loginTf.setOnAction(event -> handleLogin());
        exitButton.setOnAction(event -> handleExit());
    }

    // Method to handle login
    private void handleLogin() {
        String input = loginTf.getText().trim();
        Manager manager = null;

        // First, check if input is a number
        int managerID;
        try {
            managerID = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            ViewLoader.showStage("Incorrect format for manager ID", "/view/ErrorView.fxml", "Error", new Stage());
            return; // stop here
        }

        // Then, validate manager
        try {
            manager = getLeague().validateManager(managerID);
        } catch (UnauthorisedAccessException e) {
            ViewLoader.showStage("Invalid login credentials", "/view/ErrorView.fxml", "Error", new Stage());
            return; // stop here
        }


        ViewLoader.showStage(manager, "/view/ManagerDashboardView.fxml", "Manager Dashboard", new Stage());
        stage.close();

        /* 
        // Only proceed if manager is valid
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/ManagerDashboardView.fxml"));
            Parent dashboardRoot = loader.load();
            ManagerDashboardController controller = loader.getController();
            controller.setManager(manager);
            controller.setStage(stage);
            Scene dashboardScene = new Scene(dashboardRoot, 540, 700); // width x height
            stage.setScene(dashboardScene);
        } catch (IOException e) {
            e.printStackTrace();
        }
            */
    }



    // Method to handle exit
    private void handleExit() {
        stage.close();
    }

}
