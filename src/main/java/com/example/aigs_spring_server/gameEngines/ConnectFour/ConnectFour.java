package com.example.aigs_spring_server.gameEngines.ConnectFour;

import com.example.aigs_spring_server.game.Game;
import com.example.aigs_spring_server.gameEngines.GameEngine;

import java.util.HashMap;
import java.util.Random;

public class ConnectFour implements GameEngine {
    // Neues Spiel wird erstellt mit 6 Zeilen und 7 Spalten
    @Override
    public Game newGame(Game game) {
        long[][] board = new long[6][7]; // Connect Four Reihen/ Spalten
        game.setBoardData(board); // test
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
        // KI-Zug basierend auf Schwierigkeitsgrad
        long difficulty = game.getDifficulty();
        if (difficulty == 1) {
            makeRandomAIMove(board); // Einfache KI mit Zufallszügen
        } else {
            makeMinimaxAIMove(board); // Schwierigere KI mit Minimax-Algorithmus
        }

        // Überprüfen, ob KI gewonnen hat
        if (checkWin(board, -1)) {
            game.setResult(true);
        }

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
        // Einfache KI – Zufälliger Zug
        private void makeRandomAIMove(long[][] board) {
            Random rand = new Random();
            int col;
            do {
                col = rand.nextInt(7); // Zufällige Spalte
            } while (!isValidMove(board, col));

            for (int row = 5; row >= 0; row--) {
                if (board[row][col] == 0) {
                    board[row][col] = -1; // KI benutzt -1 anstatt 1
                    break;
                }
            }
        }

        // Schwierigere KI – Minimax-Algorithmus
        private void makeMinimaxAIMove(long[][] board) {
            int bestScore = Integer.MIN_VALUE;
            int bestCol = -1;

            // Alle Spalten prüfen
            for (int col = 0; col < 7; col++) {
                if (isValidMove(board, col)) {
                    makeTemporaryMove(board, col, -1); // Temporären Zug ausführen
                    int score = minimax(board, 5, false); // 5 Züge tief suchen
                    undoTemporaryMove(board, col); // Temporären Zug zurücknehmen
                    if (score > bestScore) { // Besten Zug aktualisieren
                        bestScore = score;
                        bestCol = col;
                    }
                }
            }

            // Besten Zug ausführen
            if (bestCol != -1) {
                for (int row = 5; row >= 0; row--) {
                    if (board[row][bestCol] == 0) {
                        board[row][bestCol] = -1; // KI benutzt -1 anstatt 1
                        break;
                    }
                }
            }
        }

        // Methode für den Minimax-Algorithmus
        private int minimax(long[][] board, int depth, boolean isMaximizing) {
            if (checkWin(board, -1)) return 100; // KI gewinnt
            if (checkWin(board, 1)) return -100; // Spieler gewinnt
            if (depth == 0) return evaluateBoard(board);

            if (isMaximizing) {
                int maxEval = Integer.MIN_VALUE;
                for (int col = 0; col < 7; col++) {
                    if (isValidMove(board, col)) {
                        makeTemporaryMove(board, col, -1);
                        int eval = minimax(board, depth - 1, false);
                        undoTemporaryMove(board, col);
                        maxEval = Math.max(maxEval, eval);
                    }
                }
                return maxEval;
            } else {
                int minEval = Integer.MAX_VALUE;
                for (int col = 0; col < 7; col++) {
                    if (isValidMove(board, col)) {
                        makeTemporaryMove(board, col, 1);
                        int eval = minimax(board, depth - 1, true);
                        undoTemporaryMove(board, col);
                        minEval = Math.min(minEval, eval);
                    }
                }
                return minEval;
            }
        }

        // Hilfsmethoden
        // Überprüfen, ob Zug möglich ist
        private boolean isValidMove(long[][] board, int col) {
            return board[0][col] == 0;
        }

        // Temporärer Zug für Bewertung von Minimax-Algorithmus
        private void makeTemporaryMove(long[][] board, int col, int player) {
            for (int row = 5; row >= 0; row--) {
                if (board[row][col] == 0) {
                    board[row][col] = player;
                    break;
                }
            }
        }

        // Temporären Zug rückgängig machen
        private void undoTemporaryMove(long[][] board, int col) {
            for (int row = 0; row < 6; row++) {
                if (board[row][col] != 0) {
                    board[row][col] = 0;
                    break;
                }
            }
        }

        private int evaluateBoard(long[][] board) {
            // Bewertung der Spielfeldsituation
            return 0;
        }
    }