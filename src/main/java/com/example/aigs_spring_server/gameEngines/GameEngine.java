package com.example.aigs_spring_server.gameEngines;

import com.example.aigs_spring_server.game.Game;
import com.example.aigs_spring_server.game.GameType;

import java.util.HashMap;

public interface GameEngine {
    @SuppressWarnings("unchecked")
    public static GameEngine getGameEngine(GameType gameType) {
        try {
            String packageName = GameEngine.class.getPackageName();
            String className = packageName + '.' + gameType.toString() + '.' + gameType.toString();
            Class<? extends GameEngine> c = (Class<? extends GameEngine>) Class.forName(className);
            GameEngine ge = c.getDeclaredConstructor().newInstance();
            return ge;
        } catch (Exception e) { // Lots of possible exceptions
            return null;
        }
    }

    // Return a new Game object
    public abstract Game newGame(Game game);

    // Return an updated Game object, or null if the move was invalid
    public abstract Game move(Game game, HashMap<String,String> move);
}
