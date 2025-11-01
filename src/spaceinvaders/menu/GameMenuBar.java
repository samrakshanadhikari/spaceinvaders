package spaceinvaders.menu;

import javax.swing.JMenuBar;
import spaceinvaders.SpaceInvadersUI;



public class GameMenuBar {
    public static JMenuBar build(SpaceInvadersUI game) {
        JMenuBar bar = new JMenuBar();
        // Use the real menu classes with actions
        bar.add(ShooterMenu.build(game));
        bar.add(InvaderMenu.build(game));
        bar.add(BulletMenu.build(game));
        bar.add(MusicMenu.build(game));
        bar.add(PowerUpMenu.build(game));
        return bar;
    }
    
}
