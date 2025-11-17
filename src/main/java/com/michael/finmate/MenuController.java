package com.michael.finmate;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.control.Button;
import java.io.IOException;

public class MenuController {

    @FXML
    private Button budgetButton;

    @FXML
    private void goToBudget() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/budget.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) budgetButton.getScene().getWindow();

            Scene scene = new Scene(root);
            scene.getStylesheets().add(getClass().getResource("/styles/budget.css").toExternalForm());

            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}