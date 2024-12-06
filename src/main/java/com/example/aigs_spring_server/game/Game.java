package com.example.aigs_spring_server.game;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;

@Entity
@Table(name = "games")
public class Game {
    @Id
    @Column(name = "token")
    private String token;
    @Column(name = "gameType")
    private GameType gameType;
    @Column(name = "difficulty")
    private Long difficulty;
    @Column(name = "options")
    private String options;
    @Column(name = "board", length = 2048)
    private String board; // Store as JSON string
    @Transient
    private long[][] boardData; // Not persisted directly

    @Column(name = "result")
    private Boolean result;

    public Game() {}

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public GameType getGameType() {
        return gameType;
    }

    public void setGameType(GameType gameType) {
        this.gameType = gameType;
    }

    public Long getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(Long difficulty) {
        this.difficulty = difficulty;
    }

    public String getOptions() {
        return options;
    }

    public void setOptions(String options) {
        this.options = options;
    }

    public long[][] getBoardData() {
        if (this.boardData == null && this.board != null) {
            ObjectMapper mapper = new ObjectMapper();
            try {
                this.boardData = mapper.readValue(this.board, long[][].class);
            } catch (JsonProcessingException e) {
                e.printStackTrace();
            }
        }
        return this.boardData;
    }

    public void setBoardData(long[][] boardData) {
        this.boardData = boardData;
        ObjectMapper mapper = new ObjectMapper();
        try {
            this.board = mapper.writeValueAsString(boardData);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
    }

    public Boolean getResult() {
        return result;
    }

    public void setResult(Boolean result) {
        this.result = result;
    }
}
