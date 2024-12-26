package com.example.aigs_spring_server.gameEngines.ConnectFour.client;

import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Circle;

public class ConnectFourView {
    private TextField serverAddressField;
    private Button pingButton;
    private Label serverStatusLabel;

    private TextField usernameField;
    private PasswordField passwordField;
    private Button loginButton;
    private Button registerButton;
    private Button logoutButton;

    private ComboBox<String> difficultyComboBox;
    private Button startGameButton;

    private GridPane boardGrid;
    private Circle[][] circles;
    private static final int ROWS = 6;
    private static final int COLS = 7;

    public ConnectFourView() {
        initializeComponents();
    }

    private void initializeComponents() {
        // Server section
        serverAddressField = new TextField("127.0.0.1:50005");
        pingButton = new Button("Ping");
        serverStatusLabel = new Label("Not Connected");

        // User section
        usernameField = new TextField();
        passwordField = new PasswordField();
        loginButton = new Button("Login");
        registerButton = new Button("Register");
        logoutButton = new Button("Logout");
        logoutButton.setDisable(true);

        // Game section
        difficultyComboBox = new ComboBox<>();
        difficultyComboBox.getItems().addAll("Easy", "Hard");
        difficultyComboBox.setValue("Easy");
        startGameButton = new Button("Start Game");
        startGameButton.setDisable(true);

        // Board section
        initializeBoard();
    }

    private void initializeBoard() {
        boardGrid = new GridPane();
        boardGrid.setAlignment(Pos.CENTER);
        boardGrid.setHgap(5);
        boardGrid.setVgap(5);

        circles = new Circle[ROWS][COLS];

        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {
                Circle circle = new Circle(30);
                circle.setFill(javafx.scene.paint.Color.WHITE);
                circle.setStroke(javafx.scene.paint.Color.BLACK);
                circles[row][col] = circle;
                boardGrid.add(circle, col, row);
            }
        }
    }

    public VBox getServerSection() {
        VBox serverSection = new VBox(5);
        serverSection.getChildren().addAll(
                new Label("Server Address:"),
                new HBox(5, serverAddressField, pingButton),
                serverStatusLabel
        );
        return serverSection;
    }

    public VBox getUserSection() {
        VBox userSection = new VBox(5);
        userSection.getChildren().addAll(
                new Label("Username:"),
                usernameField,
                new Label("Password:"),
                passwordField,
                new HBox(5, loginButton, registerButton, logoutButton)
        );
        return userSection;
    }

    public VBox getGameSection() {
        VBox gameSection = new VBox(5);
        gameSection.getChildren().addAll(
                new Label("Difficulty:"),
                difficultyComboBox,
                startGameButton
        );
        return gameSection;
    }

    public VBox getBoardSection() {
        VBox boardSection = new VBox(5);
        boardSection.getChildren().add(boardGrid);
        return boardSection;
    }

    // Getters for all UI components
    public TextField getServerAddressField() { return serverAddressField; }
    public Button getPingButton() { return pingButton; }
    public Label getServerStatusLabel() { return serverStatusLabel; }
    public TextField getUsernameField() { return usernameField; }
    public PasswordField getPasswordField() { return passwordField; }
    public Button getLoginButton() { return loginButton; }
    public Button getRegisterButton() { return registerButton; }
    public Button getLogoutButton() { return logoutButton; }
    public ComboBox<String> getDifficultyComboBox() { return difficultyComboBox; }
    public Button getStartGameButton() { return startGameButton; }
    public Circle[][] getCircles() { return circles; }
    public GridPane getBoardGrid() { return boardGrid; }
}
