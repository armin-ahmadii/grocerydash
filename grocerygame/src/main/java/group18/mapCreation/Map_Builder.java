package group18.mapCreation;


import java.awt.*;
import java.io.InputStream;
import javax.json.Json;
import javax.json.JsonArray;
import javax.json.JsonObject;
import javax.json.JsonReader;

/**
 * The Map_Builder class is responsible for creating and managing a 2D map layout using tiles.
 */
public class Map_Builder {

    private Map_Tile[][] tile_Map;
    public final int TILE_SIZE = 30;
    private int rows;
    private int cols;

    /**
     * Creates map with all tiles
     * Iterates through a string -> calls Map_Tile to draw the images in a particular spot
     */
    public Map_Builder() {
        String[] map = loadMapFromJson("/map.json");
        rows = map.length;
        cols = map[0].length();

        tile_Map = new Map_Tile[rows][cols];
        createTileMap(map);

    }

    /**
     * Loads the map layout from a JSON resource file.
     *
     * @param resourcePath path to the JSON file (e.g. "/map.json")
     * @return array of row strings representing the tile layout
     * @throws RuntimeException if the file cannot be read or parsed
     */
    private String[] loadMapFromJson(String resourcePath) {
        try (InputStream is = Map_Builder.class.getResourceAsStream(resourcePath);
             JsonReader reader = Json.createReader(is)) {

            JsonObject root = reader.readObject();
            JsonArray mapArray = root.getJsonArray("map");

            String[] map = new String[mapArray.size()];
            for (int i = 0; i < mapArray.size(); i++) {
                map[i] = mapArray.getString(i);
            }
            return map;

        } catch (Exception e) {
            throw new RuntimeException("Failed to load map from JSON: " + resourcePath, e);
        }
    }

    /**
     * This draw method draws the floors and walls.
     * @param g
     */
    public void draw(Graphics g) {
        // Pass 1: draw floors and walls
        for (int i = 0; i < tile_Map.length; i++) {
            for (int j = 0; j < tile_Map[i].length; j++) {
                Tile_Type t = tile_Map[i][j].getTileType();
                if (t == Tile_Type.Floor || t == Tile_Type.Wall || t == Tile_Type.Blocked) {
                    tile_Map[i][j].draw(g, i, j);
                }
            }
        }
        // Pass 2: Draw Objects in the middle
        for (int i = 0; i < tile_Map.length; i++) {
            for (int j = 0; j < tile_Map[i].length; j++) {
                Tile_Type t = tile_Map[i][j].getTileType();
                if (t == Tile_Type.Tech || t == Tile_Type.Meat || t == Tile_Type.Shelf || t == Tile_Type.Produce || t == Tile_Type.Exit) {
                    tile_Map[i][j].draw(g, i, j);
                }
            }
        }
    }

    /**
     * creates the tile map
     * @param map the map to be created
     */
    public void createTileMap(String[] map) {
        for (int i = 0; i < map.length; i++) {
            for (int j = 0; j < map[i].length(); j++) {
                char c = map[i].charAt(j);
                Map_Tile tile = new Map_Tile(c);
                tile_Map[i][j] = tile;
            }
        }
    }

    /**
     * Determines whether a tile at the specified pixel coordinates is solid.
     * @param x the x-coordinate in pixels
     * @param y the y-coordinate in pixels
     * @return true if the tile at the given coordinates is solid, false otherwise
     */
    public boolean isSolid(int x, int y) {
        int col = x / TILE_SIZE;
        int row = y / TILE_SIZE;
        if (col < 0 || col >= cols || row < 0 || row >= rows) {
            return true;
        }
        return tile_Map[row][col].isSolid();
    }

    /**
     * Checks if the tile at the specified row and column is solid.
     * @param row the row index of the tile to check
     * @param col the column index of the tile to check
     * @return true if the tile is solid or out of bounds, false otherwise
     */
    public boolean isSolidTile(int row, int col) {
        if (col < 0 || col >= cols || row < 0 || row >= rows) {
            return true;
        }
        return tile_Map[row][col].isSolid();
    }

    /**
     * finds the tile in the map
     * @param c the character to find
     * @return the row and column of the tile
     */
    public int[] findTile(char c) {
        Map_Tile tile = new Map_Tile(c);
        for (int i = 0; i < tile_Map.length; i++) {
            for (int j = 0; j < tile_Map[i].length; j++) {
                if (tile_Map[i][j].getTileType() == tile.getTileType()) {
                    return new int[]{i, j};
                }
            }
        }
        return null;
    }

    /**
     * Getter for rows
     * @return rows
     */
    public int getRows() {
        return rows;
    }

    /**
     * Getter for columnss
     * @return cols
     */
    public int getCols() {
        return cols;
    }

    /**
     * Getter for tile map
     * @return tile map
     */
    public Map_Tile[][] getTileMap() {
        return tile_Map;
    }

    /**
     * Getter for tile size
     * @return tile size
     */
    public int getTileSize() {
        return TILE_SIZE;
    }
}
