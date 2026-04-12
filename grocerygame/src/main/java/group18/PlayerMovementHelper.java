package group18;

import java.awt.event.KeyEvent;
import java.util.Set;

/** this helper converts held keys into player movement and facing direction. */
public class PlayerMovementHelper {

    /**
     * Calculates the movement delta for a player based on the keys currently held down.
     *
     * @param keysHeld a set of key codes representing the currently held input keys
     * @param playerSpeed the speed of the player, used to determine the magnitude of the movement delta
     * @return an array of two integers, where the first element represents the horizontal movement delta (dX),
     *         and the second element represents the vertical movement delta (dY)
     */
    public static int[] getMovementDelta(Set<Integer> keysHeld, int playerSpeed) {
        int dX = 0;
        int dY = 0;

        if (keysHeld.contains(KeyEvent.VK_W)) {
            dY -= playerSpeed;
        }
        if (keysHeld.contains(KeyEvent.VK_S)) {
            dY += playerSpeed;
        }
        if (keysHeld.contains(KeyEvent.VK_D)) {
            dX += playerSpeed;
        }
        if (keysHeld.contains(KeyEvent.VK_A)) {
            dX -= playerSpeed;
        }

        if (dX != 0 && dY != 0) {
            dX /= 1.5;
            dY /= 1.5;
        }

        return new int[]{dX, dY};
    }

    /**
     * this calculates the direction the player is facing.
     * @param keysHeld the keys currently held down
     * @return the direction the player is facing
     */
    public static int getFrame(Set<Integer> keysHeld) {
        if (keysHeld.contains(KeyEvent.VK_W)) {
            return Player.FRAME_UP;
        }
        if (keysHeld.contains(KeyEvent.VK_S)) {
            return Player.FRAME_DOWN;
        }
        if (keysHeld.contains(KeyEvent.VK_D)) {
            return Player.FRAME_RIGHT;
        }
        if (keysHeld.contains(KeyEvent.VK_A)) {
            return Player.FRAME_LEFT;
        }
        return Player.FRAME_DOWN;
    }
}
