package com.example.aigs_spring_server.gameEngines.ConnectFour.client;

import com.example.aigs_spring_server.game.Game;
import com.fasterxml.jackson.databind.ObjectMapper;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.Map;

public class ConnectFourModel {
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final HttpClient httpClient = HttpClient.newHttpClient();

    private String token;
    private final StringProperty serverStatus = new SimpleStringProperty("Not connected");
    private final ObjectProperty<Game> gameProperty = new SimpleObjectProperty<>();

    public boolean pingServer(String serverAddress) {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(new URI("http://" + serverAddress + "/ping"))
                    .timeout(Duration.of(3, ChronoUnit.SECONDS))
                    .GET()
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            return response.statusCode() == 200;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean register(String serverAddress, String username, String password) {
        try {
            Map<String, String> user = new HashMap<>();
            user.put("userName", username);
            user.put("password", password);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(new URI("http://" + serverAddress + "/users/register"))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(objectMapper.writeValueAsString(user)))
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            return response.statusCode() == 200;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean login(String serverAddress, String username, String password) {
        try {
            Map<String, String> user = new HashMap<>();
            user.put("userName", username);
            user.put("password", password);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(new URI("http://" + serverAddress + "/users/login"))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(objectMapper.writeValueAsString(user)))
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                Map<String, Object> result = objectMapper.readValue(response.body(), HashMap.class);
                token = (String) result.get("token");
                return true;
            }
            return false;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean logout(String serverAddress, String username) {
        try {
            Map<String, String> user = new HashMap<>();
            user.put("userName", username);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(new URI("http://" + serverAddress + "/users/logout"))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(objectMapper.writeValueAsString(user)))
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() == 200) {
                token = null;
                return true;
            }
            return false;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean startNewGame(String serverAddress, int difficulty) {
        try {
            Map<String, Object> gameRequest = new HashMap<>();
            gameRequest.put("token", token);
            gameRequest.put("gameType", "ConnectFour");
            gameRequest.put("difficulty", difficulty);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(new URI("http://" + serverAddress + "/game/new"))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(objectMapper.writeValueAsString(gameRequest)))
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                Game game = objectMapper.readValue(response.body(), Game.class);
                gameProperty.set(game);
                return true;
            }
            return false;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean makeMove(String serverAddress, int col) {
        try {
            Map<String, String> move = new HashMap<>();
            move.put("token", token);
            move.put("col", String.valueOf(col));

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(new URI("http://" + serverAddress + "/game/move"))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(objectMapper.writeValueAsString(move)))
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                Game game = objectMapper.readValue(response.body(), Game.class);
                gameProperty.set(game);
                return true;
            }
            return false;
        } catch (Exception e) {
            return false;
        }
    }

    public StringProperty serverStatusProperty() {
        return serverStatus;
    }

    public ObjectProperty<Game> gameProperty() {
        return gameProperty;
    }

    public String getToken() {
        return token;
    }
}
