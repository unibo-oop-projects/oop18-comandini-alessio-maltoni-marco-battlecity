package controller.file;

import java.util.List;

import controller.file.utilities.BlockUtility;
import controller.file.utilities.EnemyUtility;
import controller.file.utilities.FontUtility;
import controller.file.utilities.SceneImageUtility;
import controller.file.utilities.SpriteUtility;
import enums.GameFont;
import enums.SceneImage;
import enums.Sprite;
import enums.StageEnemies;
import enums.StageMap;
import javafx.scene.image.Image;
import javafx.scene.text.Font;
import model.Enemy;
import model.entities.Block;

/**
 * The implementation of the File Controller.
 * This class manage the images and fonts files by using
 * utilities.
 */
public final class FileControllerImpl implements FileController {

    @Override
    public Image getSprite(final Sprite sprite) {
        return SpriteUtility.getInstance().getSprite(sprite);
    }

    @Override
    public Font getFont(final GameFont font) {
        return FontUtility.getInstance().getFont(font);
    }

    @Override
    public Image getSceneImage(final SceneImage sceneImage) {
        return SceneImageUtility.getInstance().getSceneImage(sceneImage);
    }

    @Override
    public List<Block> getStageMap(final StageMap stageMap) {
        return BlockUtility.getInstance().getBlockList(stageMap);
    }

    @Override
    public List<Enemy> getStageEnemies(final StageEnemies stageEnemies) {
        return EnemyUtility.getInstance().getEnemyList(stageEnemies);
    }

}
