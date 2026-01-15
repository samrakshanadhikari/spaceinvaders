package spaceinvaders.audio;

/**
 * Custom exception for music-related errors.
 * This exception is thrown when music files cannot be loaded or played.
 * 
 * Follows OCP (Open-Closed Principle): 
 * Can be extended with specific music error types if needed in the future.
 */
public class MusicException extends Exception {
    
    /**
     * Constructs a MusicException with a detail message.
     * @param message Description of the error
     */
    public MusicException(String message) {
        super(message);
    }

    /**
     * Constructs a MusicException with a detail message and cause.
     * @param message Description of the error
     * @param cause The underlying exception that caused this error
     */
    public MusicException(String message, Throwable cause) {
        super(message, cause);
    }
}

