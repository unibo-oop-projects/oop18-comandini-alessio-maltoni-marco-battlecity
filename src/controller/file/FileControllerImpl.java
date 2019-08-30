package controller.file;

import controller.file.utilities.FontUtility;
import controller.file.utilities.ImageUtility;
import enums.Fonts;
import enums.Sprite;
import javafx.scene.image.Image;
import javafx.scene.text.Font;

/**
 * The implementation of the File Controller.
 * This class manage the images and fonts files by using
 * utilities.
 */
public final class FileControllerImpl implements FileController {

    @Override
    public Image getImage(final Sprite image) {
        return ImageUtility.getInstance().getImage(image);
    }

    @Override
    public Font getFont(final Fonts font) {
        return FontUtility.getInstance().getFont(font);
    }

}
