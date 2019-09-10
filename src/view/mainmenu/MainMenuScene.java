package view.mainmenu;

import controller.Controller;
import enums.GameMode;
import enums.GameScene;
import javafx.animation.TranslateTransition;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.paint.Color;
import javafx.util.Duration;
import view.GameSceneInterface;
import view.JavaFXView;

/**
 * Class for the Main Menu. Implemented in JavaFX. The class extends the
 * JavaFX's class Scene.
 */
public final class MainMenuScene extends Scene implements GameSceneInterface {

    // Scene Magic Numbers.
    private static final double SCENE_WIDTH = JavaFXView.STAGE_DIMESNION;
    private static final double SCENE_HEIGHT = JavaFXView.STAGE_DIMESNION;
    private static final double ANIMATION_DURATION_SECONDS = 5.0;

    // Field that store the current item selected in the menu.
    private int currentItem;
    // The controller of the game.
    private final Controller controller;
    // The boolean for the animation.
    private final boolean animation;

    /**
     * Constructor of the class.
     * 
     * @param controller the controller of the game.
     * @param animation parameter for do or not the animation
     * @param currentItem the current item selected in the menu
     */
    public MainMenuScene(final Controller controller, final boolean animation, final int currentItem) {
        super(new MainMenuPanel(), SCENE_WIDTH, SCENE_HEIGHT);
        this.controller = controller;
        this.animation = animation;
        this.currentItem = currentItem;
        init();
    }

    /**
     * Method that initialize the scene.
     */
    private void init() {
        if (animation) {
            getRoot().setLayoutY(SCENE_HEIGHT);
            animateRoot();
        } else {
            ((MainMenuPanel) getRoot()).getMenuItems().get(currentItem).setActive(true);
            setKeyPressed();
        }
        setFill(Color.BLACK);
    }

    private void animateRoot() {
        final TranslateTransition translate = new TranslateTransition(Duration.seconds(ANIMATION_DURATION_SECONDS), getRoot());
        translate.setToY(-SCENE_HEIGHT);
        translate.play();
        translate.setOnFinished(event -> {
            ((MainMenuPanel) getRoot()).getMenuItems().get(currentItem).setActive(true);
            setKeyPressed();
        });
    }

    /**
     * Set the behavior of the menu when a key is pressed.
     */
    private void setKeyPressed() {
        setOnKeyPressed(event -> {
            // Up Arrow Key.
            if (event.getCode() == KeyCode.UP) {
                if (currentItem > 0) {
                    ((MainMenuPanel) getRoot()).getMenuItems().get(currentItem).setActive(false);
                    ((MainMenuPanel) getRoot()).getMenuItems().get(--currentItem).setActive(true);
                } else if (currentItem == 0) {
                    ((MainMenuPanel) getRoot()).getMenuItems().get(currentItem).setActive(false);
                    currentItem = ((MainMenuPanel) getRoot()).getMenuItems().size() - 1;
                    ((MainMenuPanel) getRoot()).getMenuItems().get(currentItem).setActive(true);
                }
            }
            // Down Arrow Key.
            if (event.getCode() == KeyCode.DOWN) {
                if (currentItem < ((MainMenuPanel) getRoot()).getMenuItems().size() - 1) {
                    ((MainMenuPanel) getRoot()).getMenuItems().get(currentItem).setActive(false);
                    ((MainMenuPanel) getRoot()).getMenuItems().get(++currentItem).setActive(true);
                } else if (currentItem == ((MainMenuPanel) getRoot()).getMenuItems().size() - 1) {
                    ((MainMenuPanel) getRoot()).getMenuItems().get(currentItem).setActive(false);
                    currentItem = 0;
                    ((MainMenuPanel) getRoot()).getMenuItems().get(currentItem).setActive(true);
                }
            }
            // Enter Key.
            if (event.getCode() == KeyCode.ENTER) {
                if (currentItem == 0) {
                    controller.setGameMode(GameMode.ONE_PLAYER);
                    controller.setGameScene(GameScene.TRANSITION_STAGE_1P);
                } else if (currentItem == 1) {
                    controller.setGameMode(GameMode.TWO_PLAYER);
                    controller.setGameScene(GameScene.TRANSITION_STAGE_2P);
                } else if (currentItem == 2) {
                    controller.setGameMode(GameMode.CONSTRUCTION);
                    controller.setGameScene(GameScene.TRANSITION_CONSTRUCTION);
                }
            }
        });
    }

    @Override
    public void render() {
    }

}
