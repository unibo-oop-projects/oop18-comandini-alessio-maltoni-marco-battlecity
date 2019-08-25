package utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

import enums.Fonts;
import javafx.scene.text.Font;

/**
 * Class utility for load the fonts. The class uses the Singleton Pattern.
 * Implemented in JavaFx.
 * 
 * @author Marco Maltoni
 *
 */
public class FontUtility {

    // Default size of the Font.
    private static final double DEFAULT_FONT_SIZE = 10.0;

    // Instance of the class.
    private static FontUtility instance = null;

    /**
     * Method that implements the Singleton Pattern. It returns only one instance of
     * the class, created only one time.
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
     * Empty constructor of the class that load the fonts.
     */
    private FontUtility() {
    }

    /**
     * Method that return the requested font. Given a Font Enum, it open the
     * specified file and return it back.
     * 
     * @param fontEnum the enumeration of the requested font.
     * @return the requested font.
     */
    public Font getFont(final Fonts fontEnum) {
        Font font = null;
        String path = fontEnum.getPath();
        // Try to load the font from file.
        try {
            File fontFile = new File(path);
            font = Font.loadFont(new FileInputStream(fontFile), DEFAULT_FONT_SIZE);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        if (font == null) {
            System.out.println("FONT NOT FOUND");
        }
        return font;
    }

}
