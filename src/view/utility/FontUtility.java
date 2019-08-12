package view.utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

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
	
	// Fonts.
	private final Font prStartFont;
	private final Font namco;
	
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
    public FontUtility() {
    	this.prStartFont = this.loadFont(DIR+fileSeparator+"prstart.ttf", DEFAULT_FONT_SIZE);
    	this.namco = this.loadFont(DIR+fileSeparator+"namco.ttf", DEFAULT_FONT_SIZE);
    }
    
    /**
     * Method that load a font with a specified size.
     * 
     * @param fontUrl
     * @param fontSize
     * 
     * @return the font.
     */
    private Font loadFont(final String fontUrl, final double fontSize) {
    	Font font = null;
    	// Try to load the font from file.
    	try {
    		File fontFile = new File(fontUrl);
    		font = Font.loadFont(new FileInputStream(fontFile), fontSize);
    	} catch(FileNotFoundException e) {
    		e.printStackTrace();
    	}
        if(font == null) {System.out.println("FONT NOT FOUND");}
        return font;
    }
    
    /**
     * Method that return the the PrStart Font.
     * 
     * @return the PrStart Font.
     */
    public Font getPrStartFont() {
    	return this.prStartFont;
    }
    
    /**
     * Method that return the the Namco Font.
     * 
     * @return the Namco Font.
     */
    public Font getNamcoFont() {
    	return this.namco;
    }
	
}
