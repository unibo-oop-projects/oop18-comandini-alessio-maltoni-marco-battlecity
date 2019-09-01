package view.test;

import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.Test;

import controller.file.FileController;
import controller.file.FileControllerImpl;
import enums.Fonts;
import javafx.scene.text.Font;

/**
 * Class for test on the images.
 */
class ImagesTest {

    @Test
    void openAllFontsTest() {
        final FileController fc = new FileControllerImpl();
        for (final Fonts font : Fonts.values()) {
            Font fnt = fc.getFont(font);
            if (fnt == null) {
                fail();
            }
        }
    }

}
