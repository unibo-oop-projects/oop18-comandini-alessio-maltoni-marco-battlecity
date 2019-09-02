package controller.file;

import enums.GameFont;
import enums.SceneImage;
import enums.Sprite;
import javafx.scene.image.Image;
import javafx.scene.text.Font;

/**
 * The interface for the file controller.
 */
public interface FileController {

    /**
     * Method that return the sprite passed as enumeration parameter.
     * @param sprite the sprite to be returned.
     * @return the sprite chosen.
     */
    Image getSprite(Sprite sprite);

    /**
     * Method that return the font passed as enumeration parameter.
     * @param font the font to be returned.
     * @return the font chosen.
     */
    Font getFont(GameFont font);

    /**
     * Method that return the scene image passed as enumeration parameter.
     * @param sceneImage scene image font to be returned.
     * @return the scene image chosen.
     */
    Image getSceneImage(SceneImage sceneImage);
}
