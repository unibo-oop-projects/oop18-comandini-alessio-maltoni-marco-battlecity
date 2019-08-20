package view.utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

import javafx.scene.image.Image;

/**
 * Class utility for load the fonts.
 * The class uses the Singleton Pattern.
 * Implemented in JavaFx.
 * 
 * @author Marco Maltoni
 *
 */
public class ImageUtility {
	
	private static final String DIR = "images";
	private final String fileSeparator = System.getProperty("file.separator");
	
	// Instance of the class.
	private static ImageUtility instance = null;
	
	/**
	 * Method that implements the Singleton Pattern. It returns only one
	 * instance of the class, created only one time.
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
     * Constructor of the class that load the images.
     */
    private ImageUtility() {
    }
    
    public Image getImage(final String imageName) {
    	Image image = null;
    	String path = createPath(imageName);
    	// Try to load the image from file.
    	try {
    		File imageFile = new File(path);
    		image = new Image(new FileInputStream(imageFile));
    	} catch(FileNotFoundException e) {
    		e.printStackTrace();
    	}
        if(image == null) {System.out.println("IMAGE NOT FOUND");}
        return image;
    }
    
    private String createPath(final String imageName) {
    	String path = DIR + fileSeparator + imageName;
    	return path;
    }

}
