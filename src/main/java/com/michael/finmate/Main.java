package com.michael.finmate;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/views/main-screen.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1200, 700);


        // Подключаем CSS
        scene.getStylesheets().add(getClass().getResource("/styles/main-screen.css").toExternalForm());

        stage.setTitle("FinMate");
        stage.setScene(scene);
        stage.show();
        stage.setResizable(false);
    }

    public static void main(String[] args) {
        launch();
    }
}
