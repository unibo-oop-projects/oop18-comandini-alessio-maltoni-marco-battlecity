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
	
	// Images.
	private final Image mainTilteImage;
	private final Image normalYellowTankRightImage;
	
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
    public ImageUtility() {
    	this.mainTilteImage = this.loadImage(DIR+fileSeparator+"main_title.png");
    	this.normalYellowTankRightImage = this.loadImage(DIR+fileSeparator+"normal_yellow_tank_right.png");
    }
    
    /**
     * Method that load an image from a file.
     * 
     * @param imageUrl
     * 
     * @return the image.
     */
    private Image loadImage(final String imageUrl) {
    	Image image = null;
    	// Try to load the image from file.
    	try {
    		File imageFile = new File(imageUrl);
    		image = new Image(new FileInputStream(imageFile));
    	} catch(FileNotFoundException e) {
    		e.printStackTrace();
    	}
        if(image == null) {System.out.println("IMAGE NOT FOUND");}
        return image;
    }
    
    /**
     * Method that return the Main Tile image.
     * 
     * @return the Main Tile image.
     */
    public Image getMainTitleImage() {
    	return this.mainTilteImage;
    }
    
    /**
     * Method that return the Normal Yellow Tank in Right position.
     * 
     * @return the Normal Yellow Tank in Right position.
     */
    public Image getNormalYellowTankRightImage() {
    	return this.normalYellowTankRightImage;
    }

}
