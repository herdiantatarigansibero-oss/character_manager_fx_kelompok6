package com.unpri.charactermanager;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class CharacterManagerApp extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        FXMLLoader loader = new FXMLLoader(
            getClass().getResource("/view/CharacterView.fxml")
        );

        Scene scene = new Scene(loader.load());

        stage.setTitle("Character Manager v0.8 - TP19");
        stage.setScene(scene);
        stage.setMinWidth(900);
        stage.setMinHeight(650);
        stage.setWidth(1100);
        stage.setHeight(750);

        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
