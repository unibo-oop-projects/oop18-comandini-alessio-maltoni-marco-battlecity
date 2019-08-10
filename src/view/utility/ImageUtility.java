package view.utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

import javafx.scene.image.Image;

public class ImageUtility {
	
	private static final String DIR = "images";
	private final String fileSeparator = System.getProperty("file.separator");
	private final Image mainTilteImage;
	private final Image normalYellowTankRightImage;
	private static ImageUtility instance = null;
	
    public static ImageUtility getInstance() {
        if (instance == null) {
            return new ImageUtility();
        }
        return instance;
    }
    
    public ImageUtility() {
    	this.mainTilteImage = this.loadImage(DIR+fileSeparator+"main_title.png");
    	this.normalYellowTankRightImage = this.loadImage(DIR+fileSeparator+"normal_yellow_tank_right.png");
    }
    
    private Image loadImage(final String imageUrl) {
    	Image image = null;
    	try {
    		File imageFile = new File(imageUrl);
    		image = new Image(new FileInputStream(imageFile));
    	} catch(FileNotFoundException e) {
    		e.printStackTrace();
    	}
        if(image == null) {System.out.println("IMAGE NOT FOUND");}
        return image;
    }
    
    public Image getMainTitleImage() {
    	return this.mainTilteImage;
    }
    
    public Image getNormalYellowTankRightImage() {
    	return this.normalYellowTankRightImage;
    }

}
