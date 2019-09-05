package view.test;

import static org.junit.jupiter.api.Assertions.fail;

import java.util.List;

import org.junit.jupiter.api.Test;

import controller.file.FileController;
import controller.file.FileControllerImpl;
import enums.GameFont;
import enums.SceneImage;
import enums.Sprite;
import enums.StageMap;
import javafx.scene.image.Image;
import javafx.scene.text.Font;
import model.entities.Block;

/**
 * Class for test on the files.
 */
class FilesTest {

    @Test
    void openAllFontsTest() {
        final FileController fc = new FileControllerImpl();
        for (final GameFont font : GameFont.values()) {
            Font f = fc.getFont(font);
            if (f == null) {
                fail();
            }
        }
    }

    @Test
    void openAllSpritesTest() {
        final FileController fc = new FileControllerImpl();
        for (final Sprite sprite : Sprite.values()) {
            Image s = fc.getSprite(sprite);
            if (s == null) {
                fail();
            }
        }
    }

    @Test
    void openAllSceneImagesTest() {
        final FileController fc = new FileControllerImpl();
        for (final SceneImage sceneImage : SceneImage.values()) {
            Image si = fc.getSceneImage(sceneImage);
            if (si == null) {
                fail();
            }
        }
    }

    @Test
    void openAllStageMap() {
        final FileController fc = new FileControllerImpl();
        for (final StageMap stageMap : StageMap.values()) {
            List<Block> sm = fc.getStageMap(stageMap);
            if (sm == null || sm.size() == 0) {
                fail();
            }
        }
    }

}
