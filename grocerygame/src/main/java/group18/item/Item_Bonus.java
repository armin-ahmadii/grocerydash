package group18.item;

import group18.game.Game;

/**
 * Bonus items class (Additional Points)
 */
public class Item_Bonus extends Item {

    /**
     * Constructor for bonus item class.
     * @param game the game instance
     */
    public Item_Bonus(Game game) {
        type = Item_Class.Bonus;
    }

}
