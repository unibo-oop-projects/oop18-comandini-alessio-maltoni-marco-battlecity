package controller.file;

import enums.Fonts;
import enums.Sprite;
import javafx.scene.image.Image;
import javafx.scene.text.Font;

/**
 * The interface for the file controller.
 */
public interface FileController {

    /**
     * Method that return the image passed as enumeration parameter.
     * @param image the image to be returned.
     * @return the image chosen.
     */
    Image getImage(Sprite image);

    /**
     * Method that return the font passed as enumeration parameter.
     * @param font the font to be returned.
     * @return the font chosen.
     */
    Font getFont(Fonts font);
}
