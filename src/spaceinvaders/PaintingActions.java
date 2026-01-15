package spaceinvaders;

import java.awt.*;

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
}
