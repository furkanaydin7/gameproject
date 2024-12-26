package com.example.aigs_spring_server.gameEngines.ConnectFour.client;

import com.example.aigs_spring_server.game.Game;
import com.example.aigs_spring_server.gameEngines.ConnectFour.ConnectFour;
import javafx.application.Platform;
import javafx.scene.control.Alert;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public class ConnectFourController {
    private final ConnectFourModel model;
    private final ConnectFourView view;
    private String serverAddress;
    private String currentUsername;

    public ConnectFourController(ConnectFourModel model, ConnectFourView view) {
        this.model = model;
        this.view = view;
        initializeEventHandlers();
        setupGamePropertyListener();
    }

    private void initializeEventHandlers() {
        // Server connection
        view.getPingButton().setOnAction(e -> handlePing());

        // User authentication
        view.getRegisterButton().setOnAction(e -> handleRegister());
        view.getLoginButton().setOnAction(e -> handleLogin());
        view.getLogoutButton().setOnAction(e -> handleLogout());

        // Game controls
        view.getStartGameButton().setOnAction(e -> handleStartGame());

        // Board interaction
        setupBoardClickHandlers();
    }

    private void setupBoardClickHandlers() {
        Circle[][] circles = view.getCircles();
        for (int col = 0; col < 7; col++) {
            final int currentCol = col;
            for (int row = 0; row < 6; row++) {
                circles[row][col].setOnMouseClicked(e -> handleColumnClick(currentCol));
            }
        }
    }

    private void setupGamePropertyListener() {
        model.gameProperty().addListener((obs, oldGame, newGame) -> {
            if (newGame != null) {
                Platform.runLater(() -> updateBoard(newGame));
            }
        });
    }

    private void handlePing() {
        serverAddress = view.getServerAddressField().getText();
        boolean success = model.pingServer(serverAddress);

        Platform.runLater(() -> {
            view.getServerStatusLabel().setText(success ? "Connected" : "Connection failed");
            view.getLoginButton().setDisable(!success);
            view.getRegisterButton().setDisable(!success);
        });
    }

    private void handleRegister() {
        String username = view.getUsernameField().getText();
        String password = view.getPasswordField().getText();

        if (username.isEmpty() || password.isEmpty()) {
            showAlert("Error", "Username and password are required");
            return;
        }

        boolean success = model.register(serverAddress, username, password);
        if (success) {
            showAlert("Success", "Registration successful");
        } else {
            showAlert("Error", "Registration failed");
        }
    }

    private void handleLogin() {
        String username = view.getUsernameField().getText();
        String password = view.getPasswordField().getText();

        if (username.isEmpty() || password.isEmpty()) {
            showAlert("Error", "Username and password are required");
            return;
        }

        boolean success = model.login(serverAddress, username, password);
        if (success) {
            currentUsername = username;
            Platform.runLater(() -> {
                view.getLoginButton().setDisable(true);
                view.getRegisterButton().setDisable(true);
                view.getLogoutButton().setDisable(false);
                view.getStartGameButton().setDisable(false);
                view.getPasswordField().clear();
            });
        } else {
            showAlert("Error", "Login failed");
        }
    }

    private void handleLogout() {
        if (model.logout(serverAddress, currentUsername)) {
            Platform.runLater(() -> {
                view.getLoginButton().setDisable(false);
                view.getRegisterButton().setDisable(false);
                view.getLogoutButton().setDisable(true);
                view.getStartGameButton().setDisable(true);
                view.getUsernameField().clear();
                view.getPasswordField().clear();
                clearBoard();
            });
            currentUsername = null;
        }
    }

    private void handleStartGame() {
        int difficulty = view.getDifficultyComboBox().getValue().equals("Easy") ? 1 : 2;
        if (model.startNewGame(serverAddress, difficulty)) {
            clearBoard();
        } else {
            showAlert("Error", "Failed to start new game");
        }
    }

    private void handleColumnClick(int col) {
        if (model.getToken() == null) return;

        model.makeMove(serverAddress, col);
    }

    private void updateBoard(Game game) {
        ConnectFour connectFour = new ConnectFour();
        long[][] board = game.getBoardData();
        Circle[][] circles = view.getCircles();

        for (int row = 0; row < 6; row++) {
            for (int col = 0; col < 7; col++) {
                Color color = switch ((int) board[row][col]) {
                    case 1 -> Color.RED;    // Player
                    case -1 -> Color.YELLOW; // AI
                    default -> Color.WHITE;  // Empty
                };
                circles[row][col].setFill(color);
            }
        }

        if (game.getResult() != null && game.getResult()) {
            // Determine winner by checking the last move
            boolean playerWon = connectFour.checkWin(board, 1);
            boolean aiWon = connectFour.checkWin(board, -1);

            String message;
            if (playerWon) {
                message = "Congratulations! You have won!";
            } else if (aiWon) {
                message = "Game Over - The AI has won!";
            } else {
                message = "Game Over - It's a draw!";
            }

            showAlert("Game Over", message);
        }
    }

    private void clearBoard() {
        Circle[][] circles = view.getCircles();
        for (Circle[] row : circles) {
            for (Circle circle : row) {
                circle.setFill(Color.WHITE);
            }
        }
    }

    private void showAlert(String title, String content) {
        Platform.runLater(() -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle(title);
            alert.setHeaderText(null);
            alert.setContentText(content);
            alert.showAndWait();
        });
    }
}
