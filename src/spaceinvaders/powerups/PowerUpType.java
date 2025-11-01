package spaceinvaders.powerups;

/**
 * Enum representing different types of power-ups in the game.
 * Each power-up provides a different benefit to the player.
 * 
 * Follows OCP: Easy to add new power-up types by extending this enum.
 */
public enum PowerUpType {
    /**
     * Rapid Fire: Reduces shooting cooldown for faster bullet firing
     */
    RAPID_FIRE("Rapid Fire", java.awt.Color.RED),
    
    /**
     * Slow Invaders: Makes invaders fall at half speed
     */
    SLOW_INVADERS("Slow Invaders", java.awt.Color.GREEN),
    
    /**
     * Multi Shot: Fires multiple bullets at once
     */
    MULTI_SHOT("Multi Shot", java.awt.Color.YELLOW);
    
    private final String displayName;
    private final java.awt.Color color;
    
    PowerUpType(String displayName, java.awt.Color color) {
        this.displayName = displayName;
        this.color = color;
    }
    
    public String getDisplayName() {
        return displayName;
    }
    
    public java.awt.Color getColor() {
        return color;
    }
}

