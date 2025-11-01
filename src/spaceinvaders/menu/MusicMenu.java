package spaceinvaders.menu;

import javax.swing.*;
import spaceinvaders.SpaceInvadersUI;
import spaceinvaders.audio.MusicException;
import spaceinvaders.GameExceptions;

/**
 * Music menu that allows users to select from preset music or enter custom URLs/files.
 * Follows SRP: This class only handles the music menu UI and user interactions.
 * The actual music playback is delegated to MusicPlayer (in SpaceInvadersUI).
 */
public class MusicMenu {
    
    public static JMenu build(SpaceInvadersUI game) {
        JMenu menu = new JMenu("Music");

        // Preset Music 1
        JMenuItem music1 = new JMenuItem("Music Track 1");
        music1.addActionListener(e -> {
            try {
                game.getMusicPlayer().playFromResource("/spaceinvaders/resources/music/track1.wav");
                JOptionPane.showMessageDialog(null, 
                    "Now playing: Track 1", 
                    "Music Playing", 
                    JOptionPane.INFORMATION_MESSAGE);
            } catch (MusicException ex) {
                GameExceptions.showErrorDialog(
                    "Failed to play Music Track 1:\n" + ex.getMessage());
                ex.printStackTrace(); // Print stack trace for debugging
            }
        });

        // Preset Music 2 (using same file for now - you can change later)
        JMenuItem music2 = new JMenuItem("Music Track 2");
        music2.addActionListener(e -> {
            try {
                game.getMusicPlayer().playFromResource("/spaceinvaders/resources/music/track1.wav");
                JOptionPane.showMessageDialog(null, 
                    "Now playing: Track 2", 
                    "Music Playing", 
                    JOptionPane.INFORMATION_MESSAGE);
            } catch (MusicException ex) {
                GameExceptions.showErrorDialog(
                    "Failed to play Music Track 2:\n" + ex.getMessage());
                ex.printStackTrace();
            }
        });

        // Preset Music 3 (using same file for now - you can change later)
        JMenuItem music3 = new JMenuItem("Music Track 3");
        music3.addActionListener(e -> {
            try {
                game.getMusicPlayer().playFromResource("/spaceinvaders/resources/music/track1.wav");
                JOptionPane.showMessageDialog(null, 
                    "Now playing: Track 3", 
                    "Music Playing", 
                    JOptionPane.INFORMATION_MESSAGE);
            } catch (MusicException ex) {
                GameExceptions.showErrorDialog(
                    "Failed to play Music Track 3:\n" + ex.getMessage());
                ex.printStackTrace();
            }
        });

        // Custom URL or File
        JMenuItem custom = new JMenuItem("Custom (enter URL or file path)...");
        custom.addActionListener(e -> {
            String input = JOptionPane.showInputDialog(
                null,
                "Enter music URL or file path:\n" +
                "(Supported formats: WAV, AIFF, AU, MP3)\n" +
                "Example URL: https://example.com/music.mp3\n" +
                "Example file: /path/to/music.wav",
                "Custom Music",
                JOptionPane.QUESTION_MESSAGE
            );

            if (input != null && !input.trim().isEmpty()) {
                try {
                    // Determine if it's a URL or file path
                    if (input.startsWith("http://") || input.startsWith("https://")) {
                        game.getMusicPlayer().playFromUrl(input);
                    } else {
                        game.getMusicPlayer().playFromFile(input);
                    }
                    JOptionPane.showMessageDialog(null, 
                        "Now playing: Custom music", 
                        "Music Playing", 
                        JOptionPane.INFORMATION_MESSAGE);
                } catch (MusicException ex) {
                    GameExceptions.showErrorDialog(
                        "Failed to play custom music:\n" + ex.getMessage() +
                        "\n\nPlease check:\n" +
                        "- URL is accessible and points to a valid audio file\n" +
                        "- File path exists and is a supported audio format\n" +
                        "- Your internet connection (if using URL)");
                }
            }
        });

        // Stop Music
        JMenuItem stop = new JMenuItem("Stop Music");
        stop.addActionListener(e -> {
            game.getMusicPlayer().stop();
            JOptionPane.showMessageDialog(null, 
                "Music stopped", 
                "Music Control", 
                JOptionPane.INFORMATION_MESSAGE);
        });

        // Build menu
        menu.add(music1);
        menu.add(music2);
        menu.add(music3);
        menu.addSeparator();
        menu.add(custom);
        menu.addSeparator();
        menu.add(stop);

        return menu;
    }
}

