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
import view.gamegui.subscene.GameSubScene;

/**
 * Class for the game GUI. Here the user see the game on monitor.
 */
public final class GameGuiScene extends Scene implements GameSceneInterface {

    // Scene Magic Numbers.
    private static final double SCENE_WIDTH = JavaFXView.STAGE_DIMESNION;
    private static final double SCENE_HEIGHT = JavaFXView.STAGE_DIMESNION;
    private static final double LAYOUT_X_SUB_SCENE = JavaFXView.STAGE_DIMESNION / 12.8;
    private static final double LAYOUT_Y_SUB_SCENE = JavaFXView.STAGE_DIMESNION / 12.8;
    private static final double LAYOUT_X_ENEMY_ICONS = JavaFXView.STAGE_DIMESNION / 1.09;
    private static final double LAYOUT_Y_ENEMY_ICONS = JavaFXView.STAGE_DIMESNION / 9;
    private static final int N_ENEMY_ICONS = 20;

    // The controller of the game.
    private Controller controller;
    // The root of the scene.
    private AnchorPane root;
    // The sub-scene of the game.
    private GameSubScene gameSubScene;
    // The icons of the enemy to be spawned.
    private EnemyIconsPanel enemyIcons;

    /**
     * The constructor of the scene.
     * 
     * @param controller the controller of the game.
     */
    public GameGuiScene(final Controller controller) {
        super(new AnchorPane(), SCENE_WIDTH, SCENE_HEIGHT);
        this.controller = controller;
        this.gameSubScene = new GameSubScene(this.controller);
        this.enemyIcons = new EnemyIconsPanel();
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
        enemyIcons.setLayoutX(LAYOUT_X_ENEMY_ICONS);
        enemyIcons.setLayoutY(LAYOUT_Y_ENEMY_ICONS);
        root.getChildren().add(enemyIcons);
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
        enemyIcons.drawIcons(N_ENEMY_ICONS);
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
