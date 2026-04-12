package group18.item;

import group18.game.Game;

/**
 * Bonus items class (Negative Points)
 */
public class Item_Penalty extends Item {

    /**
     * Constructor for penalty item class.
     * @param game the game instance
     */
    public Item_Penalty(Game game) {
        type = Item_Class.Penalty;
    }

}
