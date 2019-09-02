package view.test;

import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.Test;

import controller.file.FileController;
import controller.file.FileControllerImpl;
import enums.Sprite;
import javafx.scene.image.Image;

/**
 * Class for test on the images.
 */
class FontsTest {

    @Test
    void openAllImagesTest() {
        final FileController fc = new FileControllerImpl();
        for (final Sprite sprite : Sprite.values()) {
            Image img = fc.getImage(sprite);
            if (img == null) {
                fail();
            }
        }
    }

}
