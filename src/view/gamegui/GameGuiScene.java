package view.gamegui;

import controller.Controller;
import enums.GameMode;
import enums.GameScene;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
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
    private static final double LAYOUT_X_SUB_SCENE = JavaFXView.STAGE_DIMESNION / 12.8;
    private static final double LAYOUT_Y_SUB_SCENE = JavaFXView.STAGE_DIMESNION / 12.8;

    // The controller of the game.
    private Controller controller;
    // The root of the scene.
    private AnchorPane root;
    // The sub-scene of the game.
    private GameSubScene gameSubScene;

    /**
     * The constructor of the scene.
     * 
     * @param controller the controller of the game.
     */
    public GameGuiScene(final Controller controller) {
        super(new AnchorPane(), SCENE_WIDTH, SCENE_HEIGHT);
        this.controller = controller;
        this.gameSubScene = new GameSubScene(this.controller);
        this.root = (AnchorPane) getRoot();
        init();
    }

    /**
     * Method that initialize the scene.
     */
    private void init() {
        gameSubScene.setLayoutX(LAYOUT_X_SUB_SCENE);
        gameSubScene.setLayoutY(LAYOUT_Y_SUB_SCENE);
        root.getChildren().add(gameSubScene);
        setKeyPressed();
    }

    /**
     * This method set the root background.
     */
    private void setRootBackground() {
        BackgroundFill backgroundFill = new BackgroundFill(Color.GREY, CornerRadii.EMPTY, Insets.EMPTY);
        Background background = new Background(backgroundFill);
        root.setBackground(background);
    }

    @Override
    public void render() {
        setFill(Color.GREY);
        setRootBackground();
        Platform.runLater(() -> gameSubScene.render());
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
