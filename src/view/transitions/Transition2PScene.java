package view.transitions;

import controller.Controller;
import enums.GameMode;
import enums.GameScene;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import view.GameSceneInterface;
import view.JavaFXView;

/**
 * 
 */
public final class Transition2PScene extends Scene implements GameSceneInterface {

    // Scene Magic Numbers.
    private static final double SCENE_WIDTH = JavaFXView.STAGE_DIMESNION;
    private static final double SCENE_HEIGHT = JavaFXView.STAGE_DIMESNION;

    // The controller of the game
    private final Controller controller;

    /**
     * Constructor method.
     * 
     * @param controller the controller of the game.
     */
    public Transition2PScene(final Controller controller) {
        super(new TransitionPanel(" 2 PLAYERS MODE ", "NOT IMPLEMENTED"), SCENE_WIDTH, SCENE_HEIGHT);
        this.controller = controller;
        init();
    }

    /**
     * Method that initialize the transition scene.
     */
    private void init() {
        setKeyPressed();
    }

    /**
     * Set the behavior of the menu when a key is pressed.
     */
    private void setKeyPressed() {
        setOnKeyPressed(event -> {
            // Enter Key.
            if (event.getCode() == KeyCode.ENTER) {
                controller.setGameMode(GameMode.INDEFINITE);
                controller.setGameScene(GameScene.MAIN_MENU_OLD2);
            }
        });
    }

    @Override
    public void render() {
    }

}
