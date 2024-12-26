package com.example.aigs_spring_server.gameEngines.ConnectFour.client;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * Der Client wurde als JavaFX mithilfe von Claude AI erstellt.
 * Der Fokus liegt auf dem Server bzw. den Spielregeln.
 */
public class ConnectFourClient extends Application {
    private ConnectFourView view;
    private ConnectFourController controller;
    private ConnectFourModel model;

    @Override
    public void start(Stage primaryStage) {
        // Initialize MVC components
        model = new ConnectFourModel();
        view = new ConnectFourView();
        controller = new ConnectFourController(model, view);

        // Create main layout
        VBox mainLayout = new VBox(10);
        mainLayout.setPadding(new Insets(10));

        // Add all view components
        mainLayout.getChildren().addAll(
                view.getServerSection(),
                view.getUserSection(),
                view.getGameSection(),
                view.getBoardSection()
        );

        Scene scene = new Scene(mainLayout, 600, 800);
        primaryStage.setTitle("Connect Four");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
