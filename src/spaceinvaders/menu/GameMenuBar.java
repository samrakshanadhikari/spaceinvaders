package spaceinvaders.menu;

import javax.swing.JMenu;
import javax.swing.JMenuBar;
import spaceinvaders.SpaceInvadersUI;



public class GameMenuBar {
    public static JMenuBar build(SpaceInvadersUI game) {
        JMenuBar bar = new JMenuBar();
        bar.add(new JMenu("Shooter Image"));
        bar.add(new JMenu("Invader Image"));
        bar.add(new JMenu("Bullet Type"));
        bar.add(new JMenu("Music"));
        return bar;
    }
    
}
