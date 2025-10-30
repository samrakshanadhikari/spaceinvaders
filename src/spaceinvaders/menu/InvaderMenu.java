package spaceinvaders.menu;

import javax.swing.*;
import spaceinvaders.SpaceInvadersUI;

public class InvaderMenu{
    public static JMenu build(SpaceInvadersUI game) {
        JMenu menu = new JMenu("Invader Image");

        // Presets – make sure these files exist in src/spaceinvaders/resources/
        JMenuItem inv1 = new JMenuItem("Invader 1");
        JMenuItem inv2 = new JMenuItem("Invader 2");
        JMenuItem inv3 = new JMenuItem("Invader 3");

        inv1.addActionListener(e -> { 
            game.imageSelection.setInvaderImageFromResource("/spaceinvaders/resources/InvaderImage.png");
            game.repaint();
        });
        inv2.addActionListener(e -> { 
            game.imageSelection.setInvaderImageFromResource("/spaceinvaders/resources/InvaderImage2.png");
            game.repaint();
        });
        inv3.addActionListener(e -> { 
            game.imageSelection.setInvaderImageFromResource("/spaceinvaders/resources/InvaderImage3.png");
            game.repaint();
        });

        // Custom URL
        JMenuItem custom = new JMenuItem("Custom (enter URL)...");
        custom.addActionListener(e -> {
            String url = JOptionPane.showInputDialog(
                null, "Enter invader image URL:", "Custom Invader Image", JOptionPane.QUESTION_MESSAGE);
            if (url != null && !url.isEmpty()) {
                game.imageSelection.setInvaderImageFromUrl(url);
                game.repaint();
            }
        });

        menu.add(inv1);
        menu.add(inv2);
        menu.add(inv3);
        menu.addSeparator();
        menu.add(custom);

        return menu;
    }
}


