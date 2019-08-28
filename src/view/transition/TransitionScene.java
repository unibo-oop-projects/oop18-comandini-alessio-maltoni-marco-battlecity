package view.transition;

import javafx.scene.Scene;
import view.mainwindow.MainWindowStage;

/**
 * 
 */
public class TransitionScene extends Scene {

    // Scene Magic Numbers.
    private static final double SCENE_WIDTH = MainWindowStage.STAGE_DIMESNION;
    private static final double SCENE_HEIGHT = MainWindowStage.STAGE_DIMESNION;

    /**
     * Constructor method.
     * 
     * @param strings the text to display at the center of the Scene.
     */
    public TransitionScene(final String... strings) {
        super(new TransitionPanel(strings), SCENE_WIDTH, SCENE_HEIGHT);
    }

}
