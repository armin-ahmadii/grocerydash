package group18.mapCreation;

/**
 * Represents different types of tiles in a map system. Each tile type is associated
 * with a solidity attribute to determine whether it can be traversed or not.
 */
public enum Tile_Type {
    Wall(true), Floor(false), Shelf (true),
    Tech(true), Meat(true), Produce(true),
    Blocked(true), Exit(false);

    private final boolean solid;

    /**
     * Constructor for Tile_Type enum.
     * @param solid solidity attribute of the tile type.
     */
    Tile_Type(boolean solid) {
        this.solid = solid;
    }

    /**
     * returns the solidity attribute of the tile type.
     * @return true if the tile is solid, false otherwise.
     */
    public boolean isSolid() {
        return solid;
    }
}