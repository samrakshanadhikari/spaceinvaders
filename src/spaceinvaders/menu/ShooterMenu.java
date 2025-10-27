package spaceinvaders.menu;

import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import spaceinvaders.SpaceInvadersUI;

public class ShooterMenu {
    public static JMenu build(SpaceInvadersUI game) {
        JMenu shooterMenu = new JMenu("Shooter Image");

        // Shooter 1
        JMenuItem shooter1 = new JMenuItem("Shooter 1");
        shooter1.addActionListener(e -> {
            game.imageSelection.setShooterImageFromResource(
                "/spaceinvaders/resources/ShooterImage.png"
            );
            game.repaint();
        });

        // Shooter 2
        JMenuItem shooter2 = new JMenuItem("Shooter 2");
        shooter2.addActionListener(e -> {
            game.imageSelection.setShooterImageFromResource(
                "/spaceinvaders/resources/ShooterImage2.png"
            );
            game.repaint();
        });

        // Shooter 3
        JMenuItem shooter3 = new JMenuItem("Shooter 3");
        shooter3.addActionListener(e -> {
            game.imageSelection.setShooterImageFromResource(
                "/spaceinvaders/resources/ShooterImage3.png"
            );
            game.repaint();
        });

        // Custom URL
        JMenuItem customUrl = new JMenuItem("Custom (enter URL)...");
        customUrl.addActionListener(e -> {
            String url = JOptionPane.showInputDialog(
                null,
                "Enter shooter image URL:",
                "Custom Shooter Image",
                JOptionPane.QUESTION_MESSAGE
            );

            if (url != null && !url.isEmpty()) {
                game.imageSelection.setShooterImageFromUrl(url);
                game.repaint();
            }
        });

        shooterMenu.add(shooter1);
        shooterMenu.add(shooter2);
        shooterMenu.add(shooter3);
        shooterMenu.addSeparator();
        shooterMenu.add(customUrl);

        return shooterMenu;
    } 
    
}
