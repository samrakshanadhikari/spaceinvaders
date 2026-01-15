package spaceinvaders.audio;

import javax.sound.sampled.*;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.IOException;
import java.net.URL;

/**
 * Handles music playback for the Space Invaders game.
 * Supports streaming music from URLs and loading from local files.
 * All music plays with continuous looping.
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
     * Plays music from a local file.
     * The music will loop continuously until stopped.
     * 
     * @param filePath Path to the local music file
     * @throws MusicException if the file doesn't exist or cannot be played
     */
    public void playFromFile(String filePath) throws MusicException {
        try {
            // Stop any currently playing music first
            stop();

            File audioFile = new File(filePath);
            
            if (!audioFile.exists()) {
                throw new MusicException("File not found: " + filePath);
            }

            AudioInputStream audioStream = AudioSystem.getAudioInputStream(audioFile);
            
            // Get a clip resource
            currentClip = AudioSystem.getClip();
            
            // Open audio clip with the stream
            currentClip.open(audioStream);
            
            // Loop continuously
            currentClip.loop(Clip.LOOP_CONTINUOUSLY);
            
            // Start playback
            currentClip.start();
            
            isPlaying = true;
            
        } catch (UnsupportedAudioFileException e) {
            throw new MusicException("Unsupported audio format: " + filePath + 
                "\nPlease use WAV, AIFF, or AU format.", e);
        } catch (IOException e) {
            throw new MusicException("Failed to read music file: " + filePath, e);
        } catch (LineUnavailableException e) {
            throw new MusicException("Audio line unavailable. Your system may not support audio playback.", e);
        }
    }

    /**
     * Plays music from a resource in the classpath (e.g., files in resources/ folder).
     * The music will loop continuously until stopped.
     * 
     * @param resourcePath Path to the resource (e.g., "/spaceinvaders/resources/music/track1.wav")
     * @throws MusicException if the resource is not found or cannot be played
     */
    public void playFromResource(String resourcePath) throws MusicException {
        try {
            // Stop any currently playing music first
            stop();

            // Try to load from classpath first
            URL resourceUrl = MusicPlayer.class.getResource(resourcePath);
            
            if (resourceUrl == null) {
                // Fallback: try as a file path (for IDE environments where resources aren't on classpath)
                String fallbackPath = resourcePath.startsWith("/") 
                    ? "src" + resourcePath 
                    : "src/" + resourcePath;
                File fallbackFile = new File(fallbackPath);
                
                if (fallbackFile.exists()) {
                    playFromFile(fallbackFile.getAbsolutePath());
                    return;
                } else {
                    throw new MusicException("Resource not found: " + resourcePath);
                }
            }

            AudioInputStream audioStream = AudioSystem.getAudioInputStream(
                new BufferedInputStream(resourceUrl.openStream())
            );
            
            // Get a clip resource
            currentClip = AudioSystem.getClip();
            
            // Open audio clip with the stream
            currentClip.open(audioStream);
            
            // Loop continuously
            currentClip.loop(Clip.LOOP_CONTINUOUSLY);
            
            // Start playback
            currentClip.start();
            
            isPlaying = true;
            
        } catch (UnsupportedAudioFileException e) {
            throw new MusicException("Unsupported audio format from resource: " + resourcePath, e);
        } catch (IOException e) {
            throw new MusicException("Failed to load music from resource: " + resourcePath, e);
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

