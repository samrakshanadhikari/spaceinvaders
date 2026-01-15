package spaceinvaders;

import java.awt.*;
import java.awt.event.*;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.util.ArrayList;
import java.util.Random;
import javax.swing.*;
import spaceinvaders.audio.MusicPlayer;
import spaceinvaders.powerups.PowerUpManager;
import spaceinvaders.powerups.PowerUpType;

public class SpaceInvadersUI extends JPanel implements ActionListener, KeyListener {

    private final Timer timer;
    public ArrayList<InvaderBox> invaderboxes;
    public ArrayList<Bullet> bullets;
    public Random random;
    public boolean moveLeft, moveRight, spacePressed;
    private final ListenerActions listenerActions;
    public final ImageSelection imageSelection;
    private final PaintingActions paintingActions;
    private final MusicPlayer musicPlayer;
    private final PowerUpManager powerUpManager;
    private int shooter_width = 50;
    private int shooter_height = 60;
    private int shooter_X_Coordinate = 200;
    public static int breakpointcounter = 0;
    // Shooting rate limiter - counts frames since last shot
    private int shootingCooldown = 0;
    private static final int SHOOTING_DELAY = 15; // Shoot every 15 frames (~300ms at 20ms/frame)
    private static final int RAPID_FIRE_DELAY = 5; // Faster shooting when rapid fire active
    // --- Bullet drawing mode (used by PaintingActions) ---
    public enum BulletMode { TRIANGLE, CIRCLE, SQUARE, IMAGE }
    private BulletMode bulletMode = BulletMode.TRIANGLE; // default
    // --- Power-up effects ---
    private boolean rapidFireActive = false;
    private boolean slowInvadersActive = false;
    private boolean multiShotActive = false;
    
    // --- Scoring system ---
    private int score = 0;
    private int highScore = 0;
    private static final int POINTS_PER_INVADER = 10;
    private static final String HIGH_SCORE_FILE = "highscore.dat";
    
    // --- Game Over state ---
    private boolean gameOver = false;

    public BulletMode getBulletMode() { return bulletMode; }
    public void setBulletMode(BulletMode mode) { this.bulletMode = mode; }


    // Constructor
    public SpaceInvadersUI() {
        //
        timer = new Timer(20, this); // 20ms delay for smoother animations
        invaderboxes = new ArrayList<>(); // Need to describe what ArrayList<> is.
        bullets = new ArrayList<>();
        random = new Random();
        moveLeft = false;
        moveRight = false;
        spacePressed = false;
        listenerActions = new ListenerActions();
        imageSelection = new ImageSelection();
        paintingActions = new PaintingActions();
        musicPlayer = new MusicPlayer();
        powerUpManager = new PowerUpManager();
        
        // Load high score from file
        loadHighScore();
        
        // Set up PropertyChangeListener for power-up events
        powerUpManager.addPropertyChangeListener(new PropertyChangeListener() {
            @Override
            public void propertyChange(PropertyChangeEvent evt) {
                handlePowerUpEvent(evt);
            }
        });
        
        // For debugging

        // Set images
        imageSelection.setGameImages();

        setFocusable(true);
        addKeyListener(this);
        timer.start();
    }

    @Override
    // Perhaps change this to specifically look for timer event or move all code to
    // ListenerActions and add overloading
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            listenerActions.updatePositions(this);
        }
        repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        listenerActions.keyPressed(e, this);
    }

    @Override
    public void keyReleased(KeyEvent e) {
        listenerActions.keyReleased(e, this);
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Not used. Not providing an implementation Violates Interface Segregation
        // Principle
        // Could be used for character keys.
    }

    @Override
    // Let's move these methods into a separate PaintUI class
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        setBackground(Color.BLACK);

        // Draw shooter (rectangle)
        paintingActions.drawShooter(g, this);

        // Draw falling invaderboxes (as images)
        paintingActions.drawInvaders(g, invaderboxes, imageSelection.getInvaderImage(), this);

        // Draw bullets (bullets)
        paintingActions.drawBullets(g, bullets, getBulletMode(), imageSelection.getBulletImage());
        
        // Draw power-ups (falling collectibles)
        paintingActions.drawPowerUps(g, this);
        
        // Draw active effect indicator
        paintingActions.drawActiveEffects(g, this);
        
        // Draw score
        paintingActions.drawScore(g, this);
        
        // Draw game over screen if game is over
        if (gameOver) {
            paintingActions.drawGameOver(g, this);
        }

    }

    public int getShooterWidth() {
        return (shooter_width);
    }

    public int getShooterHeight() {
        return (shooter_height);
    }

    public int getShooter_X_Coordinate() {
        return (shooter_X_Coordinate);
    }

    public void setShooter_X_Coordinate(int shooter_X) {
        shooter_X_Coordinate = shooter_X;
    }

    public MusicPlayer getMusicPlayer() {
        return musicPlayer;
    }

    public int getShootingCooldown() {
        return shootingCooldown;
    }

    public void setShootingCooldown(int cooldown) {
        this.shootingCooldown = cooldown;
    }

    public int getShootingDelay() {
        // Return faster delay if rapid fire is active
        return rapidFireActive ? RAPID_FIRE_DELAY : SHOOTING_DELAY;
    }

    public PowerUpManager getPowerUpManager() {
        return powerUpManager;
    }
    
    public boolean isRapidFireActive() {
        return rapidFireActive;
    }
    
    public boolean isSlowInvadersActive() {
        return slowInvadersActive;
    }
    
    public boolean isMultiShotActive() {
        return multiShotActive;
    }
    
    // --- Scoring methods ---
    
    public int getScore() {
        return score;
    }
    
    public int getHighScore() {
        return highScore;
    }
    
    public boolean isGameOver() {
        return gameOver;
    }
    
    public void setGameOver(boolean gameOver) {
        this.gameOver = gameOver;
    }
    
    /**
     * Restarts the game - resets score, clears entities, resumes game
     */
    public void restartGame() {
        gameOver = false;
        score = 0;
        invaderboxes.clear();
        bullets.clear();
        shooter_X_Coordinate = 200;
        // Deactivate all power-ups
        rapidFireActive = false;
        slowInvadersActive = false;
        multiShotActive = false;
        powerUpManager.clearActivePowerUps();
    }
    
    /**
     * Adds points to the current score
     * @param points Number of points to add
     */
    public void addScore(int points) {
        score += points;
        if (score > highScore) {
            highScore = score;
            saveHighScore();
        }
    }
    
    /**
     * Gets points awarded for destroying an invader
     * @return Points per invader
     */
    public int getPointsPerInvader() {
        return POINTS_PER_INVADER;
    }
    
    /**
     * Resets the current score (for new game)
     */
    public void resetScore() {
        score = 0;
    }
    
    /**
     * Loads high score from file
     */
    private void loadHighScore() {
        try (java.io.BufferedReader reader = new java.io.BufferedReader(
                new java.io.FileReader(HIGH_SCORE_FILE))) {
            String line = reader.readLine();
            if (line != null) {
                highScore = Integer.parseInt(line.trim());
            }
        } catch (java.io.IOException | NumberFormatException e) {
            // File doesn't exist or is invalid - start with 0
            highScore = 0;
        }
    }
    
    /**
     * Saves high score to file
     */
    private void saveHighScore() {
        try (java.io.PrintWriter writer = new java.io.PrintWriter(
                new java.io.FileWriter(HIGH_SCORE_FILE))) {
            writer.println(highScore);
        } catch (java.io.IOException e) {
            System.err.println("Failed to save high score: " + e.getMessage());
        }
    }
    
    /**
     * Handles PropertyChangeEvents from PowerUpManager
     * This is the PropertyChangeListener implementation
     */
    private void handlePowerUpEvent(PropertyChangeEvent evt) {
        String propertyName = evt.getPropertyName();
        
        switch (propertyName) {
            case "powerUpCollected":
                PowerUpType collectedType = (PowerUpType) evt.getNewValue();
                System.out.println("Power-up collected: " + collectedType.getDisplayName());
                break;
                
            case "effectActive":
                PowerUpType activeType = (PowerUpType) evt.getNewValue();
                activatePowerUpEffect(activeType);
                break;
                
            case "effectExpired":
                PowerUpType expiredType = (PowerUpType) evt.getOldValue();
                deactivatePowerUpEffect(expiredType);
                break;
        }
    }
    
    /**
     * Activates the effect of a power-up
     */
    private void activatePowerUpEffect(PowerUpType type) {
        switch (type) {
            case RAPID_FIRE:
                rapidFireActive = true;
                System.out.println("RAPID FIRE ACTIVATED!");
                break;
            case SLOW_INVADERS:
                slowInvadersActive = true;
                System.out.println("SLOW INVADERS ACTIVATED!");
                break;
            case MULTI_SHOT:
                multiShotActive = true;
                System.out.println("MULTI-SHOT ACTIVATED!");
                break;
        }
    }
    
    /**
     * Deactivates the effect of a power-up
     */
    private void deactivatePowerUpEffect(PowerUpType type) {
        switch (type) {
            case RAPID_FIRE:
                rapidFireActive = false;
                System.out.println("Rapid fire expired");
                break;
            case SLOW_INVADERS:
                slowInvadersActive = false;
                System.out.println("Slow invaders expired");
                break;
            case MULTI_SHOT:
                multiShotActive = false;
                System.out.println("Multi-shot expired");
                break;
        }
    }

    // These are the characters or objects used in the game. Create a shooter class
    // thing.

    // Inner class representing falling invaderboxes
    public class InvaderBox {
        int x, y, size;

        public InvaderBox(int x, int y, int size) {
            this.x = x;
            this.y = y;
            this.size = size;
        }
    }

    // Inner class representing bullets (bullets)
    // Look for Java bullet class
    public class Bullet {
        int x, y;

        public Bullet(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }
}
