package controller;

import au.edu.uts.ap.javafx.*;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import model.application.*;


public class ManagerDashboardController extends Controller<Manager>{

    public final Manager getManager() { return model; }

    @FXML private Label teamNameLabel;
    @FXML private ImageView teamImage;
    @FXML private Button withdrawButton;
    @FXML private Button manageButton;
    @FXML private Button swapButton;
    @FXML private Button closeButton;

    @FXML
    private void initialize() {
        updateUI();
        getManager().teamProperty().addListener((obs, oldTeam, newTeam) -> updateUI());

        // Add button functions
        withdrawButton.setOnAction(event -> handleWithdraw());
        manageButton.setOnAction(event -> handleManage());
        swapButton.setOnAction(event -> handleSwap());
        closeButton.setOnAction(event -> stage.close());
    }

    // Sets the image in the GUI to the team image
    private void setTeamImage() {
        String path;
        if (getManager().getTeam() == null) {
            path = "/view/image/none.png";
        }
        else {
            path = "/view/image/" + getManager().getTeam().getTeamName().toLowerCase() + ".png";
        }
        Image image = new Image(getClass().getResourceAsStream(path));
        teamImage.setImage(image);
    }

    // Sets the team name in the GUI
    private void setTeamName() {
        if (getManager().getTeam() == null) {
            teamNameLabel.setText("No team");
        }
        else {
            teamNameLabel.setText(getManager().getTeam().toString());
        }
    }

    // Updates the UI
    private void updateUI() {
        setTeamImage();
        setTeamName();

        boolean hasTeam = getManager().getTeam() != null;
        
        withdrawButton.setDisable(!hasTeam); 
        manageButton.setDisable(!hasTeam);
    }


    private void handleWithdraw() {
        Team team = getManager().getTeam();
        if (team != null) {
            team.setManager(null);
            getManager().assignTeam(null);
        }
    }

    private void handleManage() {
        
    }

    private void handleSwap() {
        
    }


























    /* 
    @FXML
    private void initialize() {
        teamNameLabel.setText("No team"); // default
        teamImage.setImage(new Image(getClass().getResourceAsStream("/view/image/none.png")));

        closeButton.setOnAction(event -> stage.close());

        withdrawButton.setOnAction(event -> {
            if (model != null && model.getTeam() != null) {
                model.getTeam().setManager(null);
                model.assignTeam(null);
            }
        });
    }

    public void setManager(Manager manager) {
        this.model = manager;

        // Add listener so UI auto-updates when team changes
        model.teamProperty().addListener((obs, oldTeam, newTeam) -> updateUI());

        updateUI(); // initial UI setup with actual manager
    }


    // Sets the image in the GUI to the team image
    private void setTeamImage() {
        String path;
        if (getManager().getTeam() == null) {
            path = "/view/image/none.png";
        }
        else {
            path = "/view/image/" + getManager().getTeam().getTeamName().toLowerCase() + ".png";
        }
        Image image = new Image(getClass().getResourceAsStream(path));
        teamImage.setImage(image);
    }

    // Sets the team name in the GUI
    private void setTeamName() {
        if (getManager().getTeam() == null) {
            teamNameLabel.setText("No team");
        }
        else {
            teamNameLabel.setText(getManager().getTeam().toString());
        }
    }

    // Updates the UI
    private void updateUI() {
        setTeamImage();
        setTeamName();
    }
*/
    
}
