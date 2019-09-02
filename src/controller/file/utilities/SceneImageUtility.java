package controller.file.utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

import enums.SceneImage;
import javafx.scene.image.Image;

/**
 * Class utility for load the fonts. The class uses the Singleton Pattern.
 * Implemented in JavaFx.
 */
public final class SceneImageUtility {

    // Instance of the class.
    private static final SceneImageUtility SINGLETON = new SceneImageUtility();

    /**
     * Method that implements the Singleton Pattern. It returns only one instance of
     * the class, created only one time.
     * 
     * @return the instance of the class.
     */
    public static SceneImageUtility getInstance() {
        return SINGLETON;
    }

    /**
     * Empty constructor of the class that load the images.
     */
    private SceneImageUtility() {
    }

    /**
     * Method that return the requested image. Given a Image Enum, it open the
     * specified file and return it back.
     * 
     * @param sceneImageEnum the enumeration of the requested image.
     * @return the requested image.
     */
    public Image getSceneImage(final SceneImage sceneImageEnum) {
        Image sceneImage = null;
        String path = sceneImageEnum.getPath();
        // Try to load the image from file.
        try {
            File sceneImageFile = new File(path);
            sceneImage = new Image(new FileInputStream(sceneImageFile));
        } catch (final FileNotFoundException e) {
            System.out.println("SPRITE " + sceneImage + " NOT FOUND");
        }
        return sceneImage;
    }

}
