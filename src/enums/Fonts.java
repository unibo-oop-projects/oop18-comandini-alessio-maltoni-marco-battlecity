package enums;

/**
 * This Enum identifies a font stored on the disk and its path.
 * 
 * @author Marco Maltoni
 *
 */
public enum Fonts {

    /**
     * The NAMCO Font.
     */
    NAMCO("namco.ttf"),
    /**
     * The PRESS_START Font.
     */
    PRESS_START("press_start.ttf");

    // The name which the font is stored on the disk with extension.
    private String fontName;
    // The path of the font on disk.
    private String path;
    // The directory which the font is stored.
    private static final String DIR = "fonts";
    // The file separator according the OS.
    private final String fileSeparator = System.getProperty("file.separator");

    /**
     * Constructor of the Enum.
     * 
     * @param fontName the name which the font is stored on the disk with extension.
     */
    Fonts(final String fontName) {
        this.fontName = fontName;
        path = DIR + fileSeparator + this.fontName;
    }

    /**
     * Getter method of the path of the Font.
     * 
     * @return the path of the font on disk.
     */
    public String getPath() {
        return path;
    }

}
