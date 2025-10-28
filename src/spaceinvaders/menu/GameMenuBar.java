package spaceinvaders.menu;

import javax.swing.JMenu;
import javax.swing.JMenuBar;
import spaceinvaders.SpaceInvadersUI;



public class GameMenuBar {
    public static JMenuBar build(SpaceInvadersUI game) {
        JMenuBar bar = new JMenuBar();
  // Use the real Shooter menu with actions now
        bar.add(ShooterMenu.build(game));
        bar.add(new JMenu("Invader Image"));
        bar.add(new JMenu("Bullet Type"));
        bar.add(new JMenu("Music"));
        return bar;
    }
    
}
