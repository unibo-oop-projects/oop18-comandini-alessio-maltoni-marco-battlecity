package view.utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

import javafx.scene.image.Image;
import javafx.scene.text.Font;

/**
 * Class utility for load the fonts.
 * The class uses the Singleton Pattern.
 * Implemented in JavaFx.
 * 
 * @author Marco Maltoni
 *
 */
public class FontUtility {
	
	private static final double DEFAULT_FONT_SIZE = 10.0;
	private static final String DIR = "fonts";
	private final String fileSeparator = System.getProperty("file.separator");
	
	// Instance of the class.
	private static FontUtility instance = null;
	
	/**
	 * Method that implements the Singleton Pattern. It returns only one
	 * instance of the class, created only one time.
	 * 
	 * @return the instance of the class.
	 */
    public static FontUtility getInstance() {
        if (instance == null) {
            return new FontUtility();
        }
        return instance;
    }
    
    /**
     * Constructor of the class that load the fonts.
     */
    private FontUtility() {
    }
    
    public Font getFont(final String fontName) {
    	Font font = null;
    	String path = createPath(fontName);
    	// Try to load the image from file.
    	try {
    		File fontFile = new File(path);
    		font = Font.loadFont(new FileInputStream(fontFile), DEFAULT_FONT_SIZE);
    	} catch(FileNotFoundException e) {
    		e.printStackTrace();
    	}
        if(font == null) {System.out.println("FONT NOT FOUND");}
        return font;
    }
    
    private String createPath(final String fontName) {
    	String path = DIR + fileSeparator + fontName;
    	return path;
    }
	
}
