package utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

import enums.Sprite;
import javafx.scene.image.Image;

/**
 * Class utility for load the fonts. The class uses the Singleton Pattern.
 * Implemented in JavaFx.
 * 
 * @author Marco Maltoni
 *
 */
public class ImageUtility {

    // Instance of the class.
    private static ImageUtility instance = null;

    /**
     * Method that implements the Singleton Pattern. It returns only one instance of
     * the class, created only one time.
     * 
     * @return the instance of the class.
     */
    public static ImageUtility getInstance() {
        if (instance == null) {
            return new ImageUtility();
        }
        return instance;
    }

    /**
     * Empty constructor of the class that load the images.
     */
    private ImageUtility() {
    }

    /**
     * Method that return the requested image. Given a Image Enum, it open the
     * specified file and return it back.
     * 
     * @param imageEnum the enumeration of the requested image.
     * @return the requested image.
     */
    public Image getImage(final Sprite imageEnum) {
        Image image = null;
        String path = imageEnum.getPath();
        // Try to load the image from file.
        try {
            File imageFile = new File(path);
            image = new Image(new FileInputStream(imageFile));
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        if (image == null) {
            System.out.println("IMAGE NOT FOUND");
        }
        return image;
    }

}
