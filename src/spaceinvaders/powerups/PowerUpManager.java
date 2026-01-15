package spaceinvaders.powerups;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;
import javax.swing.Timer;

/**
 * Manages all power-up spawning, collection, and effects in the game.
 * Uses PropertyChangeListener pattern to notify other components of state changes.
 * 
 * Follows SRP: Only responsible for power-up management.
 * Follows OCP: Easy to add new power-up types or behaviors.
 */
public class PowerUpManager {
    private final ArrayList<PowerUp> activePowerUps;
    private final PropertyChangeSupport propertyChangeSupport;
    private final Random random;
    
    // Configuration
    private boolean enabled;
    private double dropRate; // 0.0 to 1.0 (probability)
    
    // Active effects
    private PowerUpType currentEffect;
    private Timer effectTimer;
    private int effectDuration; // in milliseconds
    
    /**
     * Creates a new PowerUpManager with default settings
     */
    public PowerUpManager() {
        this.activePowerUps = new ArrayList<>();
        this.propertyChangeSupport = new PropertyChangeSupport(this);
        this.random = new Random();
        
        // Default configuration
        this.enabled = true;
        this.dropRate = 0.3; // 30% chance to drop
        this.effectDuration = 10000; // 10 seconds
        this.currentEffect = null;
    }
    
    /**
     * Adds a PropertyChangeListener to receive power-up events
     * 
     * @param listener The listener to add
     */
    public void addPropertyChangeListener(PropertyChangeListener listener) {
        propertyChangeSupport.addPropertyChangeListener(listener);
    }
    
    /**
     * Removes a PropertyChangeListener
     * 
     * @param listener The listener to remove
     */
    public void removePropertyChangeListener(PropertyChangeListener listener) {
        propertyChangeSupport.removePropertyChangeListener(listener);
    }
    
    /**
     * Attempts to spawn a power-up at the given location (e.g., destroyed invader)
     * 
     * @param x X-coordinate where power-up should spawn
     * @param y Y-coordinate where power-up should spawn
     */
    public void trySpawnPowerUp(int x, int y) {
        if (!enabled) {
            return;
        }
        
        // Random chance to spawn based on drop rate
        if (random.nextDouble() < dropRate) {
            // Randomly select a power-up type
            PowerUpType[] types = PowerUpType.values();
            PowerUpType type = types[random.nextInt(types.length)];
            
            PowerUp powerUp = new PowerUp(x, y, type);
            activePowerUps.add(powerUp);
            
            // Notify listeners that a power-up spawned
            propertyChangeSupport.firePropertyChange("powerUpSpawned", null, type);
        }
    }
    
    /**
     * Updates all active power-ups (movement, collision detection, cleanup)
     * 
     * @param shooterX Shooter's x-coordinate
     * @param shooterY Shooter's y-coordinate
     * @param shooterWidth Shooter's width
     * @param shooterHeight Shooter's height
     * @param screenHeight Height of game screen
     */
    public void updatePowerUps(int shooterX, int shooterY, int shooterWidth, 
                                int shooterHeight, int screenHeight) {
        if (!enabled) {
            return;
        }
        
        Iterator<PowerUp> iterator = activePowerUps.iterator();
        while (iterator.hasNext()) {
            PowerUp powerUp = iterator.next();
            
            // Update position (fall)
            powerUp.update();
            
            // Check collision with shooter
            if (powerUp.collidesWith(shooterX, shooterY, shooterWidth, shooterHeight)) {
                collectPowerUp(powerUp);
                iterator.remove();
            }
            // Check if off-screen
            else if (powerUp.isOffScreen(screenHeight)) {
                iterator.remove();
            }
        }
    }
    
    /**
     * Handles power-up collection and effect activation
     * 
     * @param powerUp The collected power-up
     */
    private void collectPowerUp(PowerUp powerUp) {
        PowerUpType type = powerUp.getType();
        
        // Notify listeners that power-up was collected
        propertyChangeSupport.firePropertyChange("powerUpCollected", null, type);
        
        // Activate the effect
        activateEffect(type);
    }
    
    /**
     * Activates a power-up effect with a timer
     * 
     * @param type Type of power-up effect to activate
     */
    private void activateEffect(PowerUpType type) {
        // Cancel previous effect if active
        if (effectTimer != null && effectTimer.isRunning()) {
            effectTimer.stop();
            deactivateEffect();
        }
        
        currentEffect = type;
        
        // Notify listeners that effect is now active
        propertyChangeSupport.firePropertyChange("effectActive", null, type);
        
        // Create timer to expire effect
        effectTimer = new Timer(effectDuration, e -> {
            deactivateEffect();
        });
        effectTimer.setRepeats(false);
        effectTimer.start();
    }
    
    /**
     * Deactivates the current power-up effect
     */
    private void deactivateEffect() {
        if (currentEffect != null) {
            PowerUpType expiredType = currentEffect;
            currentEffect = null;
            
            // Notify listeners that effect expired
            propertyChangeSupport.firePropertyChange("effectExpired", expiredType, null);
        }
    }
    
    // Configuration methods
    
    public void setEnabled(boolean enabled) {
        boolean oldValue = this.enabled;
        this.enabled = enabled;
        propertyChangeSupport.firePropertyChange("enabled", oldValue, enabled);
        
        // Clear all power-ups if disabled
        if (!enabled) {
            activePowerUps.clear();
            if (effectTimer != null && effectTimer.isRunning()) {
                effectTimer.stop();
            }
            deactivateEffect();
        }
    }
    
    public void setDropRate(double dropRate) {
        double oldValue = this.dropRate;
        this.dropRate = Math.max(0.0, Math.min(1.0, dropRate)); // Clamp 0-1
        propertyChangeSupport.firePropertyChange("dropRate", oldValue, this.dropRate);
    }
    
    public void setEffectDuration(int milliseconds) {
        int oldValue = this.effectDuration;
        this.effectDuration = milliseconds;
        propertyChangeSupport.firePropertyChange("effectDuration", oldValue, milliseconds);
    }
    
    // Getters
    
    public ArrayList<PowerUp> getActivePowerUps() {
        return activePowerUps;
    }
    
    public boolean isEnabled() {
        return enabled;
    }
    
    public double getDropRate() {
        return dropRate;
    }
    
    public int getEffectDuration() {
        return effectDuration;
    }
    
    public PowerUpType getCurrentEffect() {
        return currentEffect;
    }
    
    public boolean hasActiveEffect() {
        return currentEffect != null;
    }
    
    /**
     * Clears all active power-ups and effects (used when restarting game)
     */
    public void clearActivePowerUps() {
        activePowerUps.clear();
        if (effectTimer != null && effectTimer.isRunning()) {
            effectTimer.stop();
        }
        deactivateEffect();
    }
}

