package controller;

import au.edu.uts.ap.javafx.*;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;


public class ErrorController extends Controller<String> {

    public final String getMessage() { return model; }

    @FXML private Button closeButton;
    @FXML private Label errorLabel;

    @FXML
    private void initialize() {
        // Set error label text
        errorLabel.setText(getMessage());

        // Add close button function
        closeButton.setOnAction(event -> stage.close());
    }
}
