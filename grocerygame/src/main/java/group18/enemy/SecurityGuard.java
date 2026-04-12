package group18.enemy;

import group18.Player;
import group18.ai.Pathfinder;
import group18.mapCreation.Map_Builder;

import javax.swing.*;
import java.awt.Point;

/** this enemy type represents a security guard that can catch the player. */
public class SecurityGuard extends Enemy {

    private static final int DEFAULT_SIZE = 30;
    private static final int DEFAULT_MOVE_DELAY = 2;
    private static final double DEFAULT_MOVE_SPEED = 3.0;

    /** this stores chase state across update ticks. */
    public static class ChaseState {
        private Point target;
        private int moveCooldown;
        private int frame;

        /** this creates a chase state with a starting frame.
         * @param initialFrame the initial frame of the chase state.
         */
        public ChaseState(int initialFrame) {
            this.target = null;
            this.moveCooldown = 0;
            this.frame = initialFrame;
        }

        /**
         * getter for target
         * @return target
         */
        public Point getTarget() {
            return target;
        }

        /**
         * setter for target
         * @param target new target
         */
        public void setTarget(Point target) {
            this.target = target;
        }

        /**
         * getter for move cooldown
         * @return move cooldown
         */
        public int getMoveCooldown() {
            return moveCooldown;
        }

        /**
         * setter for move cooldown
         * @param moveCooldown new move cooldown
         */
        public void setMoveCooldown(int moveCooldown) {
            this.moveCooldown = moveCooldown;
        }

        /**
         * getter for frame
         * @return frame
         */
        public int getFrame() {
            return frame;
        }

        /**
         * setter for frame
         * @param frame new frame
         */
        public void setFrame(int frame) {
            this.frame = frame;
        }
    }

    private int detectionRange;
    private final int enemySize;
    private final int moveDelay;
    private final double moveSpeed;

    /** this constructor places the guard and sets how far it can detect the player.
     * @param x the x-coordinate of the guard
     * @param y the y-coordinate of the guard
     * @param detectionRange the range in tiles the guard can detect the player
     */
    public SecurityGuard(int x, int y, int detectionRange) {
        super(x, y, Enemy_Class.Lethal);
        this.detectionRange = detectionRange;
        this.enemySize = DEFAULT_SIZE;
        this.moveDelay = DEFAULT_MOVE_DELAY;
        this.moveSpeed = DEFAULT_MOVE_SPEED;
    }

    /** this returns the hitbox size used for the guard.
     * @return the hitbox size
     */
    public int getEnemySize() {
        return enemySize;
    }

    /** this builds a new chase state object for this guard.
     * @param initialFrame the initial frame of the chase state
     * @return a new chase state object
     */
    public ChaseState createChaseState(int initialFrame) {
        return new ChaseState(initialFrame);
    }

    /** this resets the given chase state to specific values.
     * @param state the chase state to reset
     * @param target the new target
     * @param cooldown the new cooldown
     * @param frame the new frame
     */
    public void resetChaseState(ChaseState state, Point target, int cooldown, int frame) {
        state.setTarget(target);
        state.setMoveCooldown(cooldown);
        state.setFrame(frame);
    }

    /** this marks the guard as actively chasing the player.
     * @param player the player to chase
     */
    public void chasePlayer(Player player) {
        this.currentAction = Enemy_Action.Chase;
    }

    /**
     * Immutable set of animation frame indices used to render movement in each direction.
     * The values correspond to the frame shown when the entity is moving left, down, up, or right.
     */
    public static class FrameSet{
        private final int left, down, up, right;

        /**
         * Constructor for FrameSet.
         * @param left 0-based index of the frame shown when the entity is moving left.
         * @param down 0-based index of the frame shown when the entity is moving down.
         * @param up 0-based index of the frame shown when the entity is moving up.
         * @param right 0-based index of the frame shown when the entity is moving right.
         */
        public FrameSet(int left, int down, int up, int right) {
            this.left = left;
            this.down = down;
            this.up = up;
            this.right = right;
        }

        /**
         * getter for left
         * @return left
         */
        public int getLeft() { return left; }

        /**
         * getter for down
         * @return down
         */
        public int getDown() { return down; }

        /**
         * getter for up
         * @return up
         */
        public int getUp() { return up; }

        /**
         * getter for right
         * @return right
         */
        public int getRight() { return right; }
    }

    /** this updates guard movement against the current player state.
     * @param map the map to check against
     * @param player the player to check against
     * @param chaseState the chase state to update
     * @param frames the animation frames to use for movement
     */
    public void update(
            Map_Builder map,
            Player player,
            ChaseState chaseState,
            FrameSet frames
    ) {
        chasePlayer(player);
        moveTowardPlayer(
                map,
                player.getX(),
                player.getY(),
                chaseState,
                frames
        );
    }

    /** this moves the guard toward the player using pathfinding and movement limits.
     * @param map the map to check against
     * @param playerX the x-coordinate of the player
     * @param playerY the y-coordinate of the player
     * @param chaseState the chase state to update
     * @param frames the animation frames to use for movement
     */
    public void moveTowardPlayer(
            Map_Builder map,
            int playerX,
            int playerY,
            ChaseState chaseState,
            FrameSet frames
    ) {
        double enemyPosX = getX();
        double enemyPosY = getY();

        if (chaseState.getTarget() == null) {
            chaseState.setMoveCooldown(chaseState.getMoveCooldown() + 1);
            if (chaseState.getMoveCooldown() < this.moveDelay) {
                return;
            }
            chaseState.setMoveCooldown(0);

            Point nextStep = Pathfinder.getNextStep(
                    map,
                    getX(),
                    getY(),
                    playerX,
                    playerY
            );

            if (nextStep == null || !canMoveTo(map, nextStep.x, nextStep.y, this.enemySize, this.enemySize)) {
                return;
            }

            chaseState.setTarget(nextStep);
        }



        double dx = chaseState.getTarget().x - enemyPosX;
        double dy = chaseState.getTarget().y - enemyPosY;
        double distance = Math.hypot(dx, dy);

        if (distance < 0.001) {
            chaseState.setTarget(null);
            return;
        }

        if (Math.abs(dx) > Math.abs(dy)) {
            chaseState.setFrame(dx > 0 ? frames.getRight() : frames.getLeft());
        } else {
            chaseState.setFrame(dy > 0 ? frames.getDown() : frames.getUp());
        }

        double step = Math.min(this.moveSpeed, distance);
        int nextX = (int) Math.round(enemyPosX + (dx / distance) * step);
        int nextY = (int) Math.round(enemyPosY + (dy / distance) * step);

        if (canMoveTo(map, nextX, nextY, this.enemySize, this.enemySize)) {
            setX(nextX);
            setY(nextY);
        } else {
            chaseState.setTarget(null);
            return;
        }

        if (Math.abs(getX() - chaseState.target.x) <= 1
                && Math.abs(getY() - chaseState.target.y) <= 1) {
            setX(chaseState.target.x);
            setY(chaseState.target.y);
            chaseState.setTarget(null);        }
    }

    /** this checks if the guard overlaps the player hitbox.
     * @param playerX the x-coordinate of the player
     * @param playerY the y-coordinate of the player
     * @param playerWidth the width of the player's bounding box
     * @param playerHeight the height of the player's bounding box
     * @return true if the player overlaps the guard's hitbox, false otherwise
     */
    public boolean overlapsPlayer(int playerX, int playerY, int playerWidth, int playerHeight) {
        return playerX < getX() + this.enemySize
                && playerX + playerWidth > getX()
                && playerY < getY() + this.enemySize
                && playerY + playerHeight > getY();
    }

    /** this checks collision with the player entity and hitbox size.
     * @param player the player to check against
     * @param playerWidth the width of the player's bounding box
     * @param playerHeight the height of the player's bounding box
     * @return true if the player overlaps the guard's hitbox, false otherwise
     */
    public boolean collidesWithPlayer(Player player, int playerWidth, int playerHeight) {
        return overlapsPlayer(player.getX(), player.getY(), playerWidth, playerHeight);
    }

    /** this checks whether a movement rectangle is inside walkable map tiles.
     * @param map the map to check against
     * @param x the x-coordinate of the top-left corner of the rectangle
     * @param y the y-coordinate of the top-left corner of the rectangle
     * @param width the width of the rectangle
     * @param height the height of the rectangle
     * @return true if the rectangle is inside walkable map tiles, false otherwise
     */
    private boolean canMoveTo(Map_Builder map, int x, int y, int width, int height) {
        return !map.isSolid(x, y)
                && !map.isSolid(x + width - 1, y)
                && !map.isSolid(x, y + height - 1)
                && !map.isSolid(x + width - 1, y + height - 1);
    }

    /**
     * checks if the guard is at the exact same position as the player.
     * @param player the player to check against
     * @return true if the guard is at the player's position, false otherwise
     */
    public boolean catchesPlayer(Player player) {
        return getX() == player.getX() && getY() == player.getY();
    }
}
