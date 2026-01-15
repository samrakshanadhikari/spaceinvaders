package spaceinvaders.menu;

import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;

import spaceinvaders.SpaceInvadersUI;

public class BulletMenu {
    public static JMenu build(SpaceInvadersUI game) {
        JMenu menu = new JMenu("Bullet Type");

        // Shape options (count as 3 predefined choices)
        JMenuItem tri = new JMenuItem("Triangle");
        JMenuItem cir = new JMenuItem("Circle");
        JMenuItem sqr = new JMenuItem("Square");

        tri.addActionListener(e -> { game.setBulletMode(SpaceInvadersUI.BulletMode.TRIANGLE); game.repaint(); });
        cir.addActionListener(e -> { game.setBulletMode(SpaceInvadersUI.BulletMode.CIRCLE);   game.repaint(); });
        sqr.addActionListener(e -> { game.setBulletMode(SpaceInvadersUI.BulletMode.SQUARE);   game.repaint(); });

        // Image options (preset + custom URL)
        JMenuItem img1 = new JMenuItem("Image 1 (preset)");
        JMenuItem img2 = new JMenuItem("Image 2 (preset)");
        JMenuItem custom = new JMenuItem("Custom (enter URL)...");

        img1.addActionListener(e -> {
            game.imageSelection.setBulletImageFromResource("/spaceinvaders/resources/Bullet1.png");
            game.setBulletMode(SpaceInvadersUI.BulletMode.IMAGE);
            game.repaint();
        });

        img2.addActionListener(e -> {
            game.imageSelection.setBulletImageFromResource("/spaceinvaders/resources/Bullet2.png");
            game.setBulletMode(SpaceInvadersUI.BulletMode.IMAGE);
            game.repaint();
        });

        custom.addActionListener(e -> {
            String url = JOptionPane.showInputDialog(
                null, "Enter bullet image URL:", "Custom Bullet Image", JOptionPane.QUESTION_MESSAGE);
            if (url != null && !url.isEmpty()) {
                game.imageSelection.setBulletImageFromUrl(url);
                game.setBulletMode(SpaceInvadersUI.BulletMode.IMAGE);
                game.repaint();
            }
        });

        menu.add(tri);
        menu.add(cir);
        menu.add(sqr);
        menu.addSeparator();
        menu.add(img1);
        menu.add(img2);
        menu.add(custom);
        return menu;
    }
}
