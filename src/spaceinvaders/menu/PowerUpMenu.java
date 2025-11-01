package spaceinvaders.menu;

import javax.swing.*;
import spaceinvaders.SpaceInvadersUI;

/**
 * Menu for configuring power-up system settings.
 * Allows users to enable/disable power-ups and configure drop rates.
 * 
 * Follows SRP: Only handles power-up menu UI and configuration.
 */
public class PowerUpMenu {
    
    public static JMenu build(SpaceInvadersUI game) {
        JMenu menu = new JMenu("Power-Ups");
        
        // Enable/Disable Power-Ups
        JCheckBoxMenuItem enablePowerUps = new JCheckBoxMenuItem("Enable Power-Ups");
        enablePowerUps.setSelected(game.getPowerUpManager().isEnabled());
        enablePowerUps.addActionListener(e -> {
            boolean enabled = enablePowerUps.isSelected();
            game.getPowerUpManager().setEnabled(enabled);
            
            String status = enabled ? "enabled" : "disabled";
            JOptionPane.showMessageDialog(null,
                "Power-ups " + status + "!",
                "Power-Up Settings",
                JOptionPane.INFORMATION_MESSAGE);
        });
        
        // Drop Rate: Rare
        JMenuItem rareDropRate = new JMenuItem("Drop Rate: Rare (10%)");
        rareDropRate.addActionListener(e -> {
            game.getPowerUpManager().setDropRate(0.1);
            JOptionPane.showMessageDialog(null,
                "Power-up drop rate set to Rare (10%)",
                "Drop Rate Changed",
                JOptionPane.INFORMATION_MESSAGE);
        });
        
        // Drop Rate: Common
        JMenuItem commonDropRate = new JMenuItem("Drop Rate: Common (30%)");
        commonDropRate.addActionListener(e -> {
            game.getPowerUpManager().setDropRate(0.3);
            JOptionPane.showMessageDialog(null,
                "Power-up drop rate set to Common (30%)",
                "Drop Rate Changed",
                JOptionPane.INFORMATION_MESSAGE);
        });
        
        // Drop Rate: Frequent
        JMenuItem frequentDropRate = new JMenuItem("Drop Rate: Frequent (60%)");
        frequentDropRate.addActionListener(e -> {
            game.getPowerUpManager().setDropRate(0.6);
            JOptionPane.showMessageDialog(null,
                "Power-up drop rate set to Frequent (60%)",
                "Drop Rate Changed",
                JOptionPane.INFORMATION_MESSAGE);
        });
        
        // Effect Duration: Short
        JMenuItem shortDuration = new JMenuItem("Effect Duration: Short (5s)");
        shortDuration.addActionListener(e -> {
            game.getPowerUpManager().setEffectDuration(5000);
            JOptionPane.showMessageDialog(null,
                "Power-up effects will last 5 seconds",
                "Duration Changed",
                JOptionPane.INFORMATION_MESSAGE);
        });
        
        // Effect Duration: Medium
        JMenuItem mediumDuration = new JMenuItem("Effect Duration: Medium (10s)");
        mediumDuration.addActionListener(e -> {
            game.getPowerUpManager().setEffectDuration(10000);
            JOptionPane.showMessageDialog(null,
                "Power-up effects will last 10 seconds",
                "Duration Changed",
                JOptionPane.INFORMATION_MESSAGE);
        });
        
        // Effect Duration: Long
        JMenuItem longDuration = new JMenuItem("Effect Duration: Long (20s)");
        longDuration.addActionListener(e -> {
            game.getPowerUpManager().setEffectDuration(20000);
            JOptionPane.showMessageDialog(null,
                "Power-up effects will last 20 seconds",
                "Duration Changed",
                JOptionPane.INFORMATION_MESSAGE);
        });
        
        // Info about power-up types
        JMenuItem info = new JMenuItem("Power-Up Info...");
        info.addActionListener(e -> {
            String message = "Power-Up Types:\n\n" +
                "🔴 RAPID FIRE (Red)\n" +
                "  - Shoot 3x faster!\n\n" +
                "🟢 SLOW INVADERS (Green)\n" +
                "  - Invaders fall at half speed!\n\n" +
                "🟡 MULTI-SHOT (Yellow)\n" +
                "  - Fire 3 bullets at once!\n\n" +
                "Destroy invaders to spawn power-ups.\n" +
                "Catch them with your shooter!";
            
            JOptionPane.showMessageDialog(null,
                message,
                "Power-Up Information",
                JOptionPane.INFORMATION_MESSAGE);
        });
        
        // Build menu
        menu.add(enablePowerUps);
        menu.addSeparator();
        menu.add(new JLabel("  Drop Rate:"));
        menu.add(rareDropRate);
        menu.add(commonDropRate);
        menu.add(frequentDropRate);
        menu.addSeparator();
        menu.add(new JLabel("  Effect Duration:"));
        menu.add(shortDuration);
        menu.add(mediumDuration);
        menu.add(longDuration);
        menu.addSeparator();
        menu.add(info);
        
        return menu;
    }
}

