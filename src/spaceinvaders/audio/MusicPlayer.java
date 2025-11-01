package spaceinvaders.audio;

import javax.sound.sampled.*;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.net.URL;

/**
 * Handles music playback for the Space Invaders game.
 * Supports streaming music from URLs with continuous looping.
 * 
 * Follows SRP (Single Responsibility Principle): 
 * This class has one responsibility - managing music playback.
 */
public class MusicPlayer {
    private Clip currentClip;
    private boolean isPlaying;

    /**
     * Constructs a new MusicPlayer with no music playing.
     */
    public MusicPlayer() {
        this.isPlaying = false;
    }

    /**
     * Plays music from a URL (streaming or direct link to audio file).
     * The music will loop continuously until stopped.
     * 
     * @param urlString The URL of the music file
     * @throws MusicException if the URL is invalid or music cannot be played
     */
    public void playFromUrl(String urlString) throws MusicException {
        try {
            // Stop any currently playing music first
            stop();

            // Create URL and open audio stream
            URL url = new URL(urlString);
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(
                new BufferedInputStream(url.openStream())
            );

            // Get a clip resource
            currentClip = AudioSystem.getClip();
            
            // Open audio clip with the stream
            currentClip.open(audioStream);
            
            // Loop continuously (LOOP_CONTINUOUSLY = -1, means infinite loop)
            currentClip.loop(Clip.LOOP_CONTINUOUSLY);
            
            // Start playback
            currentClip.start();
            
            isPlaying = true;
            
        } catch (java.net.MalformedURLException e) {
            throw new MusicException("Invalid URL: " + urlString, e);
        } catch (UnsupportedAudioFileException e) {
            throw new MusicException("Unsupported audio format from URL: " + urlString + 
                "\nSupported formats: WAV, AIFF, AU", e);
        } catch (IOException e) {
            throw new MusicException("Failed to load music from URL: " + urlString + 
                "\nCheck your internet connection or verify the URL is accessible.", e);
        } catch (LineUnavailableException e) {
            throw new MusicException("Audio line unavailable. Your system may not support audio playback.", e);
        }
    }

    /**
     * Stops the currently playing music.
     * If no music is playing, this method does nothing.
     */
    public void stop() {
        if (currentClip != null && currentClip.isRunning()) {
            currentClip.stop();
            currentClip.close();
        }
        isPlaying = false;
    }

    /**
     * Checks if music is currently playing.
     * 
     * @return true if music is playing, false otherwise
     */
    public boolean isPlaying() {
        return isPlaying && currentClip != null && currentClip.isRunning();
    }
}

