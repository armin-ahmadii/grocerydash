package group18.game;

import group18.enemy.SecurityGuard;
import group18.Score_Tracker;

import java.util.List;

/**
 * Utility class for managing and resetting the game state.
 */
public class GameStateResetHelper {

    /**
     * Represents the state data required to reset a game to its initial state.
     */
    public static class ResetStateData {
        public int playerX;
        public int playerY;

        public int score;
        public boolean score_saved;
        public long startTime;
        public long endTime;
        public List<Integer> Highscores;

        public boolean gameOver;
        public boolean gameWon;
        public boolean gameStarted;
        public boolean gamePaused;

        public int currentFrame;
        public int securityCurrentFrame;

        public SecurityGuard securityGuard;
        public double enemyPosX;
        public double enemyPosY;
        public java.awt.Point enemyTarget;
        public int enemyMoveCooldown;

        public int[] itemX;
        public int[] itemY;
        public boolean[] itemCollected;
    }

    /**
     * creates a new game state snapshot.
     * @param FRAME_DOWN the current frame.
     * @return a new game state snapshot.
     */
    public static ResetStateData createResetState(int FRAME_DOWN) {
        ResetStateData data = new ResetStateData();

        data.playerX = 165;
        data.playerY = 730;

        data.score = 0;
        data.score_saved = false;
        data.startTime = 0;
        data.endTime = 0;
        data.Highscores = Score_Tracker.loadScore();

        data.gameOver = false;
        data.gameWon = false;
        data.gameStarted = false;
        data.gamePaused = false;

        data.currentFrame = FRAME_DOWN;
        data.securityCurrentFrame = FRAME_DOWN;

        data.securityGuard = new SecurityGuard(500, 350, 100);
        data.enemyPosX = data.securityGuard.getX();
        data.enemyPosY = data.securityGuard.getY();
        data.enemyTarget = null;
        data.enemyMoveCooldown = 0;

        return data;
    }
}
