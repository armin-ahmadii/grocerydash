package group18.game;

/** this helper contains win condition checks used by the game panel. */
public final class GameRulesHelper {

    private GameRulesHelper() {
    }

    /**
     * Determines whether the player's position intersects with the exit area.
     * @param playerX the X-coordinate of the player's top-left corner
     * @param playerY the Y-coordinate of the player's top-left corner
     * @param playerWidth the width of the player's hitbox
     * @param playerHeight the height of the player's hitbox
     * @param exitX the X-coordinate of the exit's top-left corner
     * @param exitY the Y-coordinate of the exit's top-left corner
     * @param exitSize the width and height of the square exit area
     * @return true if the player's hitbox intersects with the exit area; false otherwise
     */
    public static boolean isPlayerAtExit(
            int playerX,
            int playerY,
            int playerWidth,
            int playerHeight,
            int exitX,
            int exitY,
            int exitSize
    ) {
        return playerX < exitX + exitSize
                && playerX + playerWidth > exitX
                && playerY < exitY + exitSize
                && playerY + playerHeight > exitY;
    }

    /**
     * this checks whether the player has won the game.
     * @param alreadyWon whether the game has already been won
     * @param allMainItemsCollected whether all main items have been collected
     * @param playerAtExit whether the player has reached the exit
     * @return true if the player has won the game
     */
    public static boolean hasWon(
            boolean alreadyWon,
            boolean allMainItemsCollected,
            boolean playerAtExit) {
        return !alreadyWon && allMainItemsCollected && playerAtExit;
    }
}
