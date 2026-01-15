package spaceinvaders;

import java.awt.*;
import spaceinvaders.powerups.PowerUp;
import spaceinvaders.powerups.PowerUpType;

public class PaintingActions {

    public PaintingActions() {

    }

    public void drawShooter(Graphics g, SpaceInvadersUI game) {
        Image shooter_image = game.imageSelection.getShooterImage();
        int shooter_height = game.getShooterHeight();
        int shooter_width = game.getShooterWidth();
        int shooter_X_Coordinate = game.getShooter_X_Coordinate();
        int shooter_Y_Coordinate = game.getHeight() - shooter_height;

        g.drawImage(shooter_image, shooter_X_Coordinate, shooter_Y_Coordinate, shooter_width, shooter_height, game);

    }

    public void drawInvaders(Graphics g, java.util.List<SpaceInvadersUI.InvaderBox> invaderboxes, Image invaderboxImage,
            SpaceInvadersUI game) {
        for (SpaceInvadersUI.InvaderBox invaderbox : invaderboxes) {
            g.drawImage(invaderboxImage, invaderbox.x, invaderbox.y, invaderbox.size, invaderbox.size, game);
        }
    }

    public void drawBullets(Graphics g,
            java.util.List<SpaceInvadersUI.Bullet> bullets,
            SpaceInvadersUI.BulletMode mode,
            Image bulletImg) {
        for (SpaceInvadersUI.Bullet bullet : bullets) {
            switch (mode) {
                case TRIANGLE -> {
                    g.setColor(Color.YELLOW);
                    int[] x = { bullet.x, bullet.x - 5, bullet.x + 5 };
                    int[] y = { bullet.y, bullet.y + 10, bullet.y + 10 };
                    g.fillPolygon(x, y, 3);
                }
                case CIRCLE -> {
                    g.setColor(Color.CYAN);
                    g.fillOval(bullet.x - 4, bullet.y - 4, 8, 8);
                }
                case SQUARE -> {
                    g.setColor(Color.GREEN);
                    g.fillRect(bullet.x - 4, bullet.y - 4, 8, 8);
                }
                case IMAGE -> {
                    if (bulletImg != null) {
                        g.drawImage(bulletImg, bullet.x - 6, bullet.y - 6, 12, 12, null);
                    } else {
                        // fallback if image not set
                        g.setColor(Color.ORANGE);
                        g.fillRect(bullet.x - 3, bullet.y - 3, 6, 6);
                    }
                }
            }
        }
    }
    
    /**
     * Draws all active power-ups on the screen
     * 
     * @param g Graphics context
     * @param game Game instance with power-up manager
     */
    public void drawPowerUps(Graphics g, SpaceInvadersUI game) {
        java.util.ArrayList<PowerUp> powerUps = game.getPowerUpManager().getActivePowerUps();
        
        for (PowerUp powerUp : powerUps) {
            // Set color based on power-up type
            g.setColor(powerUp.getType().getColor());
            
            // Draw as filled circle with border
            g.fillOval(powerUp.getX(), powerUp.getY(), powerUp.getSize(), powerUp.getSize());
            
            // Draw border
            g.setColor(Color.WHITE);
            g.drawOval(powerUp.getX(), powerUp.getY(), powerUp.getSize(), powerUp.getSize());
            
            // Draw star symbol in center (simple)
            g.setColor(Color.WHITE);
            int centerX = powerUp.getX() + powerUp.getSize() / 2;
            int centerY = powerUp.getY() + powerUp.getSize() / 2;
            g.fillOval(centerX - 3, centerY - 3, 6, 6);
        }
    }
    
    /**
     * Draws active power-up effect indicators at the top of the screen
     * 
     * @param g Graphics context
     * @param game Game instance
     */
    public void drawActiveEffects(Graphics g, SpaceInvadersUI game) {
        PowerUpType currentEffect = game.getPowerUpManager().getCurrentEffect();
        
        if (currentEffect != null) {
            // Draw indicator box at top of screen
            g.setColor(new Color(0, 0, 0, 180)); // Semi-transparent black
            g.fillRect(10, 10, 200, 40);
            
            // Draw border in effect color
            g.setColor(currentEffect.getColor());
            g.drawRect(10, 10, 200, 40);
            
            // Draw effect name
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 14));
            g.drawString("ACTIVE: " + currentEffect.getDisplayName(), 20, 30);
            
            // Draw colored indicator circle
            g.setColor(currentEffect.getColor());
            g.fillOval(170, 20, 15, 15);
        }
    }
    
    /**
     * Draws the current score and high score at the top-right of the screen
     * 
     * @param g Graphics context
     * @param game Game instance
     */
    public void drawScore(Graphics g, SpaceInvadersUI game) {
        // Set font and color
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 18));
        
        // Get score values
        int score = game.getScore();
        int highScore = game.getHighScore();
        
        // Draw current score at top-right
        String scoreText = "Score: " + score;
        int scoreWidth = g.getFontMetrics().stringWidth(scoreText);
        g.drawString(scoreText, game.getWidth() - scoreWidth - 20, 30);
        
        // Draw high score below current score
        g.setFont(new Font("Arial", Font.PLAIN, 14));
        g.setColor(new Color(255, 215, 0)); // Gold color for high score
        String highScoreText = "High: " + highScore;
        int highScoreWidth = g.getFontMetrics().stringWidth(highScoreText);
        g.drawString(highScoreText, game.getWidth() - highScoreWidth - 20, 50);
    }
    
    /**
     * Draws the game over screen with final score and restart instructions
     * 
     * @param g Graphics context
     * @param game Game instance
     */
    public void drawGameOver(Graphics g, SpaceInvadersUI game) {
        // Semi-transparent overlay
        g.setColor(new Color(0, 0, 0, 200));
        g.fillRect(0, 0, game.getWidth(), game.getHeight());
        
        // Game Over title
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 48));
        String gameOverText = "GAME OVER";
        int titleWidth = g.getFontMetrics().stringWidth(gameOverText);
        g.drawString(gameOverText, (game.getWidth() - titleWidth) / 2, game.getHeight() / 2 - 80);
        
        // Final Score
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 32));
        String scoreText = "Final Score: " + game.getScore();
        int scoreWidth = g.getFontMetrics().stringWidth(scoreText);
        g.drawString(scoreText, (game.getWidth() - scoreWidth) / 2, game.getHeight() / 2 - 20);
        
        // High Score
        if (game.getScore() >= game.getHighScore()) {
            g.setColor(new Color(255, 215, 0)); // Gold
            g.setFont(new Font("Arial", Font.BOLD, 24));
            String newHighScore = "NEW HIGH SCORE!";
            int highScoreWidth = g.getFontMetrics().stringWidth(newHighScore);
            g.drawString(newHighScore, (game.getWidth() - highScoreWidth) / 2, game.getHeight() / 2 + 20);
        } else {
            g.setColor(new Color(200, 200, 200));
            g.setFont(new Font("Arial", Font.PLAIN, 20));
            String highScoreText = "High Score: " + game.getHighScore();
            int highScoreWidth = g.getFontMetrics().stringWidth(highScoreText);
            g.drawString(highScoreText, (game.getWidth() - highScoreWidth) / 2, game.getHeight() / 2 + 20);
        }
        
        // Restart instructions
        g.setColor(Color.CYAN);
        g.setFont(new Font("Arial", Font.PLAIN, 20));
        String restartText = "Press 'R' to Restart";
        int restartWidth = g.getFontMetrics().stringWidth(restartText);
        g.drawString(restartText, (game.getWidth() - restartWidth) / 2, game.getHeight() / 2 + 80);
    }
}
