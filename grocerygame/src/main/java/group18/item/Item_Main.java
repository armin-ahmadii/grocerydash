package group18.item;

import group18.game.Game;

import java.util.List;

/**
 * Main Items Class (Required Items)
 */
public class Item_Main extends Item{

    /** this constructor sets the game reference and marks the item as main type.
     * @param game the game instance
     */
    public Item_Main(Game game) {
        type = Item_Class.Main;
    }

    /** this returns true when every required main item is already collected.
     * @param items the list of items
     * @return true if all items are collected
     */
    public static boolean areAllCollected(List<Item_Main> items) {
        for (Item_Main item : items) {
            if (!item.collected) {
                return false;
            }
        }
        return true;
    }
}
