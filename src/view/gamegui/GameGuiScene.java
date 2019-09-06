package view.gamegui;

import controller.Controller;
import enums.GameMode;
import enums.GameScene;
import javafx.animation.TranslateTransition;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.paint.Color;
import javafx.util.Duration;
import view.GameSceneInterface;
import view.JavaFXView;
import view.gamegui.subscene.GameSubScene;
import view.mainmenu.MainMenuPanel;

/**
 * Class for the game GUI. Here the user see the game on monitor.
 */
public final class GameGuiScene extends Scene implements GameSceneInterface {

    // Scene Magic Numbers.
    private static final double SCENE_WIDTH = JavaFXView.STAGE_DIMESNION;
    private static final double SCENE_HEIGHT = JavaFXView.STAGE_DIMESNION;
    private static final double ANIMATION_DURATION_SECONDS = 1.0;
    private static final double SUB_SCENE_LAYOUT_X = JavaFXView.STAGE_DIMESNION / 12.8;
    private static final double SUB_SCENE_LAYOUT_Y = JavaFXView.STAGE_DIMESNION / 12.8;
    private static final double ENEMY_ICONS_LAYOUT_X = JavaFXView.STAGE_DIMESNION / 1.09;
    private static final double ENEMY_ICONS_LAYOUT_Y = JavaFXView.STAGE_DIMESNION / 11.0;
    private static final double LIFE_PANEL_P1_LAYOUT_X = JavaFXView.STAGE_DIMESNION / 1.09;
    private static final double LIFE_PANEL_P1_LAYOUT_Y = JavaFXView.STAGE_DIMESNION / 1.85;
    private static final double LIFE_PANEL_P2_LAYOUT_X = JavaFXView.STAGE_DIMESNION / 1.09;
    private static final double LIFE_PANEL_P2_LAYOUT_Y = JavaFXView.STAGE_DIMESNION / 1.57;
    private static final double STAGE_PANEL_LAYOUT_X = JavaFXView.STAGE_DIMESNION / 1.09;
    private static final double STAGE_PANEL_LAYOUT_Y = JavaFXView.STAGE_DIMESNION / 1.30;
    private static final int N_ENEMY_ICONS = 20;
    private static final int P1_LIVES = 2;
    private static final int P2_LIVES = 2;

    // The controller of the game.
    private Controller controller;
    // The root of the scene.
    private AnchorPane root;
    // The sub-scene of the game.
    private GameSubScene gameSubScene;
    // The icons of the enemy to be spawned.
    private EnemyIconsPanel enemyIcons;
    // The Life Panel for player 1.
    private LifePanel lifePanel1;
    // The Life Panel for player 2.
    private LifePanel lifePanel2;
    // The Stage Panel.
    private StagePanel stagePanel;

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
        this.lifePanel1 = new LifePanel(1);
        if (controller.getGameMode().equals(GameMode.TWO_PLAYER)) {
            this.lifePanel2 = new LifePanel(2);
        }
        this.stagePanel = new StagePanel(this.controller.getLevel());
        this.root = (AnchorPane) getRoot();
        init();
    }

    /**
     * Method that initialize the scene.
     */
    private void init() {
        setFill(Color.GREY);
        setRootBackground();

        /* The sub-scene of the game */
        gameSubScene.setLayoutX(SUB_SCENE_LAYOUT_X);
        gameSubScene.setLayoutY(SUB_SCENE_LAYOUT_Y);
        root.getChildren().add(gameSubScene);

        /* The enemy-icons panel */
        enemyIcons.setLayoutX(ENEMY_ICONS_LAYOUT_X);
        enemyIcons.setLayoutY(ENEMY_ICONS_LAYOUT_Y);
        root.getChildren().add(enemyIcons);

        /* The life panel for the player 1 */
        lifePanel1.setLayoutX(LIFE_PANEL_P1_LAYOUT_X);
        lifePanel1.setLayoutY(LIFE_PANEL_P1_LAYOUT_Y);
        root.getChildren().add(lifePanel1);

        if (controller.getGameMode().equals(GameMode.TWO_PLAYER)) {
            /* The life panel for the player 2 */
            lifePanel2.setLayoutX(LIFE_PANEL_P2_LAYOUT_X);
            lifePanel2.setLayoutY(LIFE_PANEL_P2_LAYOUT_Y);
            root.getChildren().add(lifePanel2);
        }

        /* The stage panel with the number of the level */
        stagePanel.setLayoutX(STAGE_PANEL_LAYOUT_X);
        stagePanel.setLayoutY(STAGE_PANEL_LAYOUT_Y);
        root.getChildren().add(stagePanel);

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
        enemyIcons.drawIcons(N_ENEMY_ICONS);
        lifePanel1.drawNLives(P1_LIVES);
        if (controller.getGameMode().equals(GameMode.TWO_PLAYER)) {
            lifePanel2.drawNLives(P2_LIVES);
        }
        gameSubScene.render();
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
                controller.setGameScene(GameScene.POINTS_RECAP);
            }
        });
    }

}
