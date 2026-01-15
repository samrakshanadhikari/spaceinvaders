package spaceinvaders;

import java.awt.*;
import java.awt.event.*;
import java.util.Iterator;

public class ListenerActions {

    public void updatePositions(SpaceInvadersUI game) {
        int shooter_X_Coordinate = game.getShooter_X_Coordinate();
        int shooter_Width = game.getShooterWidth();
        // Move shooter left or right
        if (game.moveLeft && shooter_X_Coordinate > 0) {
            game.setShooter_X_Coordinate(shooter_X_Coordinate - 5);
        }
        if (game.moveRight && shooter_X_Coordinate < game.getWidth() - shooter_Width) {
            game.setShooter_X_Coordinate(shooter_X_Coordinate + 5);
        }

        // Continuous shooting - shoot while space is held
        if (game.spacePressed && game.getShootingCooldown() <= 0) {
            int shooter_width = game.getShooterWidth();
            int shooter_height = game.getShooterHeight();
            int bulletY = game.getHeight() - shooter_height;
            
            // Multi-shot power-up: fire 3 bullets
            if (game.isMultiShotActive()) {
                game.bullets.add(game.new Bullet(shooter_X_Coordinate + shooter_width / 2, bulletY));
                game.bullets.add(game.new Bullet(shooter_X_Coordinate + shooter_width / 2 - 15, bulletY));
                game.bullets.add(game.new Bullet(shooter_X_Coordinate + shooter_width / 2 + 15, bulletY));
            } else {
                // Normal single bullet
                game.bullets.add(game.new Bullet(shooter_X_Coordinate + shooter_width / 2, bulletY));
            }
            
            // Reset cooldown (faster if rapid fire active)
            game.setShootingCooldown(game.getShootingDelay());
        }
        
        // Decrement cooldown every frame
        if (game.getShootingCooldown() > 0) {
            game.setShootingCooldown(game.getShootingCooldown() - 1);
        }

        // Add new falling invaderboxs randomly
        if (game.random.nextInt(100) < 2) {
            int x = game.random.nextInt(game.getWidth());
            game.invaderboxes.add(game.new InvaderBox(x, 0, 40)); // Example size 40
        }

        // Move invaderboxes down (slower if SLOW_INVADERS power-up is active)
        int invaderSpeed = game.isSlowInvadersActive() ? 1 : 2; // Half speed when active
        Iterator<SpaceInvadersUI.InvaderBox> invaderboxIterator = game.invaderboxes.iterator();
        while (invaderboxIterator.hasNext()) {
            SpaceInvadersUI.InvaderBox invaderbox = invaderboxIterator.next();
            invaderbox.y += invaderSpeed;
            
            // Check if invader reached the bottom (hits shooter area)
            int shooterY = game.getHeight() - game.getShooterHeight();
            if (invaderbox.y + invaderbox.size >= shooterY) {
                // Check if invader collides with shooter
                Rectangle invaderRect = new Rectangle(invaderbox.x, invaderbox.y, invaderbox.size, invaderbox.size);
                Rectangle shooterRect = new Rectangle(
                    shooter_X_Coordinate, 
                    shooterY, 
                    shooter_Width, 
                    game.getShooterHeight()
                );
                
                if (invaderRect.intersects(shooterRect)) {
                    // Game Over - invader hit the shooter!
                    game.setGameOver(true);
                    return;
                }
            }
            
            if (invaderbox.y > game.getHeight()) {
                invaderboxIterator.remove(); // Remove invaderboxes that go off the screen
            }
        }

        // Move bullets up
        Iterator<SpaceInvadersUI.Bullet> bulletIterator = game.bullets.iterator();
        while (bulletIterator.hasNext()) {
            SpaceInvadersUI.Bullet bullet = bulletIterator.next();
            bullet.y -= 5;
            if (bullet.y < 0) {
                bulletIterator.remove(); // Remove bullets that go off the screen
            }
        }

        // Check for bullet-invaderbox collisions
        bulletIterator = game.bullets.iterator();
        while (bulletIterator.hasNext()) {
            SpaceInvadersUI.Bullet bullet = bulletIterator.next();
            invaderboxIterator = game.invaderboxes.iterator();
            while (invaderboxIterator.hasNext()) {
                SpaceInvadersUI.InvaderBox invaderbox = invaderboxIterator.next();
                if (new Rectangle(bullet.x - 5, bullet.y, 10, 10).intersects(
                        new Rectangle(invaderbox.x, invaderbox.y, invaderbox.size, invaderbox.size))) {
                    
                    // Add score for destroying invader
                    game.addScore(game.getPointsPerInvader());
                    
                    // Spawn power-up at invader location (before removing it)
                    game.getPowerUpManager().trySpawnPowerUp(invaderbox.x, invaderbox.y);
                    
                    bulletIterator.remove();
                    invaderboxIterator.remove();
                    break;
                }
            }
        }
        
        // Update power-ups (falling animation and collision detection)
        game.getPowerUpManager().updatePowerUps(
            shooter_X_Coordinate, 
            game.getHeight() - game.getShooterHeight(),
            shooter_Width, 
            game.getShooterHeight(),
            game.getHeight()
        );
    }

    public void keyPressed(KeyEvent e, SpaceInvadersUI game) {
        int key = e.getKeyCode();
        
        // If game over, only allow restart with R key
        if (game.isGameOver()) {
            if (key == KeyEvent.VK_R) {
                game.restartGame();
            }
            return;
        }
        
        // Normal game controls
        if (key == KeyEvent.VK_LEFT) {
            game.moveLeft = true;
        }
        if (key == KeyEvent.VK_RIGHT) {
            game.moveRight = true;
        }
        if (key == KeyEvent.VK_SPACE) {
            game.spacePressed = true;
        }
    }

    public void keyReleased(KeyEvent e, SpaceInvadersUI game) {
        int key = e.getKeyCode();
        if (key == KeyEvent.VK_LEFT) {
            game.moveLeft = false;
        }
        if (key == KeyEvent.VK_RIGHT) {
            game.moveRight = false;
        }
        if (key == KeyEvent.VK_SPACE) {
            game.spacePressed = false;
        }
    }
}
