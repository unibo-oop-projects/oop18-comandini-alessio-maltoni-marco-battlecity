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
<<<<<<< HEAD
	private final Image mainTilte;
	private final Image playerTank;
=======
	private final Image blockBrick;
	private final Image blockSteel;
	private final Image mainTilte;
	private final Image tankNormalYellowRight;
>>>>>>> f45e06095993d8251c466db056db19eed4cfd47d
	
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
    	this.mainTilte = this.loadImage(DIR+fileSeparator+"main_title.png");
<<<<<<< HEAD
    	this.playerTank = this.loadImage(DIR+fileSeparator+"player_tank.png");
=======
    	this.tankNormalYellowRight = this.loadImage(DIR+fileSeparator+"tank_normal_yellow_right.png");
    	this.blockBrick = this.loadImage(DIR+fileSeparator+"block_brick.png");
    	this.blockSteel = this.loadImage(DIR+fileSeparator+"block_steel.png");
>>>>>>> f45e06095993d8251c466db056db19eed4cfd47d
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
     * Method that return the Block Brick image.
     * 
     * @return the Block Brick image.
     */
    public Image getBlockBrickImage() {
    	return this.blockBrick;
    }
    
    /**
     * Method that return the Block Steel image.
     * 
     * @return the Block Steel image.
     */
    public Image getBlockSteelImage() {
    	return this.blockSteel;
    }
    
    /**
     * Method that return the Main Tile image.
     * 
     * @return the Main Tile image.
     */
    public Image getMainTitleImage() {
    	return this.mainTilte;
    }
    
    /**
     * Method that return the Tank Normal Yellow in Right position.
     * 
     * @return the Tank Normal Yellow in Right position.
     */
<<<<<<< HEAD
    public Image getPlayerTankImage() {
    	return this.playerTank;
=======
    public Image getTankNormalYellowRightImage() {
    	return this.tankNormalYellowRight;
>>>>>>> f45e06095993d8251c466db056db19eed4cfd47d
    }

}
