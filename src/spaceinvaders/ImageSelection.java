package spaceinvaders;

import java.awt.Image;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import javax.imageio.ImageIO;
import javax.swing.*;

public class ImageSelection {
    private Image shooterImage;
    private Image invaderImage;
    private Image bulletImage;
public Image getBulletImage() { return bulletImage; }


    public Image getShooterImage() {
        return shooterImage;
    }

    public Image getInvaderImage() {
        return invaderImage;
    }

    public void setGameImages() {
         // Use classpath resources; these do NOT show any popups
    setShooterImageFromResource("/spaceinvaders/resources/ShooterImage.png");
    setInvaderImageFromResource("/spaceinvaders/resources/InvaderImage.png");
    }
@Deprecated
@SuppressWarnings("unused")
 // menus replace this; kept to show we modified existing code
    private static Image loadImage(String imageType, String defaultResourcePath) {
        String imageUrl = JOptionPane.showInputDialog(null,
                "Enter URL for " + imageType + " image (or leave blank for default):");

        // Need to handle case where url is not an image, ie a png or jpeg.
        if (imageUrl != null && !imageUrl.isEmpty()) {
            try {
                URI uri = new URI(imageUrl);
                return ImageIO.read(uri.toURL());
            } catch (IllegalArgumentException e) {
                GameExceptions.showErrorDialog(
                        "Illegal Argument " + imageUrl + " : " + e.getMessage()
                                + "\nLoading default image instead");
            } catch (URISyntaxException e) {
                GameExceptions.showErrorDialog(
                        "URL Syntax error for " + imageUrl + " : " + e.getMessage()
                                + "\nLoading default image instead");
            } catch (MalformedURLException e) {
                GameExceptions.showErrorDialog(
                        "Malformed URL for " + imageUrl + " : " + e.getMessage()
                                + "\nLoading default image instead");
            } catch (IOException e) {
                GameExceptions.showErrorDialog(
                        "Failed to load " + imageUrl + " : " + e.getMessage()
                                + "\nLoading default image instead");
            }
        }

        // If no URL is provided or URL fails, load the default resource
        try {
            return ImageIO.read(ImageSelection.class.getResource(defaultResourcePath));
        } catch (IOException e) {
            GameExceptions.showErrorDialog("Failed to load default " + imageType + " image: " + e.getMessage());
        }

        return null;
    }
    // Load shooter image from a resource in the repo (for preset Shooter 1 / 2 / 3)
    public void setShooterImageFromResource(String resourcePath) {
        try {
            java.awt.Image img = null;

            // Try classpath first (works when resources are bundled on classpath)
            java.net.URL url = ImageSelection.class.getResource(resourcePath);
            if (url != null) {
                System.out.println("[ImageSelection] Loading shooter from CLASSPATH: " + resourcePath);
                img = javax.imageio.ImageIO.read(url);
            }
    
            // Fallback for VS Code "Run Main" where resources aren't on classpath
            if (img == null) {
                String filePath = resourcePath.startsWith("/")
                        ? "src" + resourcePath
                        : "src/" + resourcePath;
                java.io.File f = new java.io.File(filePath);
                if (f.exists()) {
                    System.out.println("[ImageSelection] Loading shooter from FILESYSTEM: " + f.getAbsolutePath());
                    img = javax.imageio.ImageIO.read(f);
                }
                else{
                    System.out.println("[ImageSelection] Fallback file does NOT exist: " + f.getAbsolutePath());  
                }
            }
    
            if (img == null) {
                throw new java.io.IOException("Unsupported or unreadable image: " + resourcePath);
            }
    
            shooterImage = img;
            System.out.println("[ImageSelection] Shooter image set successfully.");
        } catch (Exception e) {
            GameExceptions.showErrorDialog(
                "Failed to load shooter image from resource " + resourcePath + ": " + e.getMessage()
            );
            e.printStackTrace();
        }
    }

    // Load shooter image from a URL typed by the user in the menu
    public void setShooterImageFromUrl(String urlString) {
        try {
            URI uri = new URI(urlString);
            shooterImage = ImageIO.read(uri.toURL());
        } catch (Exception e) {
            GameExceptions.showErrorDialog(
                "Failed to load shooter image from URL: " + urlString + "\n" + e.getMessage()
            );
        }
    }
    // --- Minimal invader loaders (no fallback) ---

public void setInvaderImageFromResource(String resourcePath) {
    try {
        // Works when the resource is on the classpath (e.g., "/spaceinvaders/resources/InvaderImage2.png")
        java.net.URL url = ImageSelection.class.getResource(resourcePath);
        if (url == null) throw new java.io.IOException("Not found on classpath: " + resourcePath);
        invaderImage = javax.imageio.ImageIO.read(url);
    } catch (Exception e) {
        GameExceptions.showErrorDialog(
            "Failed to load invader image from resource " + resourcePath + ": " + e.getMessage()
        );
        e.printStackTrace();
    }
}


public void setInvaderImageFromUrl(String urlString) {
    try {
        java.net.URI uri = new java.net.URI(urlString);
        java.awt.Image img = javax.imageio.ImageIO.read(uri.toURL());
        if (img == null) throw new java.io.IOException("URL did not return a readable image");
        invaderImage = img;
    } catch (Exception e) {
        GameExceptions.showErrorDialog(
            "Failed to load invader image from URL: " + urlString + "\n" + e.getMessage()
        );
        e.printStackTrace();
    }
}
public void setBulletImageFromResource(String resourcePath) {
    try {
        java.net.URL url = ImageSelection.class.getResource(resourcePath);
        if (url == null) throw new java.io.IOException("Not found on classpath: " + resourcePath);
        bulletImage = javax.imageio.ImageIO.read(url);
    } catch (Exception e) {
        GameExceptions.showErrorDialog(
            "Failed to load bullet image from resource " + resourcePath + ": " + e.getMessage());
        e.printStackTrace();
    }
}

public void setBulletImageFromUrl(String urlString) {
    try {
        java.net.URI uri = new java.net.URI(urlString);
        java.awt.Image img = javax.imageio.ImageIO.read(uri.toURL());
        if (img == null) throw new java.io.IOException("URL did not return a readable image");
        bulletImage = img;
    } catch (Exception e) {
        GameExceptions.showErrorDialog(
            "Failed to load bullet image from URL: " + urlString + "\n" + e.getMessage());
        e.printStackTrace();
    }
}


}
