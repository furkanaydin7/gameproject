package com.example.aigs_spring_server.gameEngines.ConnectFour;

import com.example.aigs_spring_server.game.Game;
import com.example.aigs_spring_server.gameEngines.GameEngine;

import java.util.HashMap;

public class ConnectFour implements GameEngine {
    // Neues Spiel wird erstellt mit 6 Zeilen und 7 Spalten
    @Override
    public Game newGame(Game game) {
        long[][] board = new long[6][7]; // Connect Four Reihen/ Spalten
        game.setBoardData(board);
        game.setResult(false);
        return game;
    }

    // Methode für Spielzüge
    @Override
    public Game move(Game game, HashMap<String, String> move) {
        int col = Integer.parseInt(move.get("col"));
        long[][] board = game.getBoardData();

        // Spielerzug validieren und ausführen
        if (!makePlayerMove(board, col)) {
            return null; // Ungültiger Zug
        }

        // Überprüfen, ob der Spieler gewonnen hat
        if (checkWin(board, 1)) {
            game.setResult(true);
            game.setBoardData(board);
            return game;
        }

    // Hilfsmethode Spielerzug
    private boolean makePlayerMove(long[][] board, int col) {
        for (int row = 5; row >= 0; row--) { // Von unten nach oben
            if (board[row][col] == 0) { // Freies Feld finden
                board[row][col] = 1; // 1 = Spieler
                return true;
            }
        }
        return false; // Spalte voll
    }

    // Überprüfen wer gewonnen hat
    public boolean checkWin(long[][] board, int player) {
        // Horizontal
        for (int row = 0; row < 6; row++) {
            for (int col = 0; col < 4; col++) {
                if (board[row][col] == player &&
                        board[row][col+1] == player &&
                        board[row][col+2] == player &&
                        board[row][col+3] == player) {
                    return true;
                }
            }
        }

        // Vertikal
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 7; col++) {
                if (board[row][col] == player &&
                        board[row+1][col] == player &&
                        board[row+2][col] == player &&
                        board[row+3][col] == player) {
                    return true;
                }
            }
        }

        // Diagonal aufsteigend
        for (int row = 3; row < 6; row++) {
            for (int col = 0; col < 4; col++) {
                if (board[row][col] == player &&
                        board[row-1][col+1] == player &&
                        board[row-2][col+2] == player &&
                        board[row-3][col+3] == player) {
                    return true;
                }
            }
        }

        // Diagonal absteigend
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 4; col++) {
                if (board[row][col] == player &&
                        board[row+1][col+1] == player &&
                        board[row+2][col+2] == player &&
                        board[row+3][col+3] == player) {
                    return true;
                }
            }
        }

        return false;
    }
}