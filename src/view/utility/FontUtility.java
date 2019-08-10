package view.utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

import javafx.scene.text.Font;

public class FontUtility {
	
	private static final double DEFAULT_FONT_SIZE = 10.0;
	private static final String DIR = "fonts";
	private final String fileSeparator = System.getProperty("file.separator");
	private final Font prStartFont;
	private final Font namco;
	private static FontUtility instance = null;
	
    public static FontUtility getInstance() {
        if (instance == null) {
            return new FontUtility();
        }
        return instance;
    }
    
    public FontUtility() {
    	this.prStartFont = this.loadFont(DIR+fileSeparator+"prstart.ttf", DEFAULT_FONT_SIZE);
    	this.namco = this.loadFont(DIR+fileSeparator+"namco.ttf", DEFAULT_FONT_SIZE);
    }
    
    private Font loadFont(final String fontUrl, final double fontSize) {
    	Font font = null;
    	try {
    		File fontFile = new File(fontUrl);
    		font = Font.loadFont(new FileInputStream(fontFile), fontSize);
    	} catch(FileNotFoundException e) {
    		e.printStackTrace();
    	}
        if(font == null) {System.out.println("FONT NOT FOUND");}
        return font;
    }
    
    public Font getPrStartFont() {
    	return this.prStartFont;
    }
    
    public Font getNamcoFont() {
    	return this.namco;
    }
	
}
