package view.gamegui;

import controller.Controller;
import enums.GameMode;
import enums.GameScene;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import view.GameSceneInterface;
import view.JavaFXView;

/**
 * Class for the game GUI. Here the user see the game on monitor.
 */
public final class GameGuiScene extends Scene implements GameSceneInterface {

    // Scene Magic Numbers.
    private static final double SCENE_WIDTH = JavaFXView.STAGE_DIMESNION;
    private static final double SCENE_HEIGHT = JavaFXView.STAGE_DIMESNION;

    // The controller of the game.
    private Controller controller;
    private VBox root;

    /**
     * The constructor of the scene.
     * 
     * @param controller the controller of the game.
     */
    public GameGuiScene(final Controller controller) {
        super(new VBox(), SCENE_WIDTH, SCENE_HEIGHT);
        this.controller = controller;
        this.root = (VBox) getRoot();
        init();
    }

    /**
     * Method that initialize the scene.
     */
    private void init() {
        setFill(Color.GREY);
        setKeyPressed();
    }

    @Override
    public void render() {
        root.getChildren().add(new Label("Ciao"));
    }

    /**
     * Set the behavior of the menu when a key is pressed.
     */
    private void setKeyPressed() {
        setOnKeyPressed(event -> {
            // Enter Key.
            if (event.getCode() == KeyCode.ENTER) {
                controller.stopGame();
                controller.setGameMode(GameMode.INDEFINITE);
                controller.setGameScene(GameScene.GAME_OVER);
            }
        });
    }

}
