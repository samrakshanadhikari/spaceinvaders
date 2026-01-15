package spaceinvaders.powerups;

/**
 * Represents an individual power-up object in the game.
 * Power-ups fall from the top and can be collected by the shooter.
 * 
 * Follows SRP: This class only manages power-up state and position.
 * Movement and collision logic are handled by PowerUpManager.
 */
public class PowerUp {
    private int x;
    private int y;
    private final int size;
    private final PowerUpType type;
    private final int fallSpeed;
    
    /**
     * Creates a new power-up at the specified position
     * 
     * @param x Initial x-coordinate
     * @param y Initial y-coordinate  
     * @param type Type of power-up
     */
    public PowerUp(int x, int y, PowerUpType type) {
        this.x = x;
        this.y = y;
        this.type = type;
        this.size = 25; // Power-up size in pixels
        this.fallSpeed = 2; // Falls at 2 pixels per frame
    }
    
    /**
     * Updates the power-up position (falls downward)
     */
    public void update() {
        y += fallSpeed;
    }
    
    /**
     * Checks if power-up has fallen off the bottom of the screen
     * 
     * @param screenHeight Height of the game screen
     * @return true if off-screen
     */
    public boolean isOffScreen(int screenHeight) {
        return y > screenHeight;
    }
    
    /**
     * Checks if this power-up collides with a rectangle (shooter)
     * 
     * @param rectX Rectangle x-coordinate
     * @param rectY Rectangle y-coordinate
     * @param rectWidth Rectangle width
     * @param rectHeight Rectangle height
     * @return true if collision detected
     */
    public boolean collidesWith(int rectX, int rectY, int rectWidth, int rectHeight) {
        return x < rectX + rectWidth &&
               x + size > rectX &&
               y < rectY + rectHeight &&
               y + size > rectY;
    }
    
    // Getters
    public int getX() {
        return x;
    }
    
    public int getY() {
        return y;
    }
    
    public int getSize() {
        return size;
    }
    
    public PowerUpType getType() {
        return type;
    }
    
    public int getFallSpeed() {
        return fallSpeed;
    }
}

