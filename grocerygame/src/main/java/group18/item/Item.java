package group18.item;

import group18.game.Game_Entity;

/**
 * Master class for stationary items
 */
public abstract class
Item extends Game_Entity {
    /**
     * The entity's score value. Can be negative (Punishments)
     */
    public int value;

    /**
     * Limits for the number of items of each type that can be collected.
     */
    public static int main_limit = 3;
    /**
     * Represents the maximum limit for the number of bonus items
     */
    public static int bonus_limit = 4;
    /**
     * Represents the maximum limit for the number of penalty items
     */
    public static int penalty_limit = 3;

    /**
     * Enum determining Item Class
     */
    Item_Class type;

    public boolean collected = false;

    /**
     * Sets the value of the item
     *
     * @param value the new entity value.
     */
    public void setValue(int value) {
        this.value = value;
    }

    /**
     * Gets the value of the item.
     * @return the value of the item.
     */
    public int getValue() {
        return value;
    }

    /**
     * checks if the player hitbox overlaps this item hitbox.
     * @param playerX player x position
     * @param playerY player y position
     * @param playerWidth player width
     * @param playerHeight player height
     * @return true when the player touches the item
     */
    protected boolean isTouchedByPlayer(int playerX, int playerY, int playerWidth, int playerHeight) {
        return playerX < getX() + 20
                && playerX + playerWidth > getX()
                && playerY < getY() + 20
                && playerY + playerHeight > getY();
    }

    /**
     * Checks if the item is touched by the player and, if so, marks it as collected
     * @param playerX the x-coordinate of the player's position
     * @param playerY the y-coordinate of the player's position
     * @param playerWidth the width of the player's bounding box
     * @param playerHeight the height of the player's bounding box
     * @return the value of the item if collected, or 0 if the item is not collected
     */
    public int collectIfTouched(int playerX, int playerY, int playerWidth, int playerHeight) {
        if (collected || !isTouchedByPlayer(playerX, playerY, playerWidth, playerHeight)) {
            return 0;
        }
        collected = true;
        return value;
    }
}
