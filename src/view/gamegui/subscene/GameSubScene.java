package view.gamegui.subscene;

import controller.Controller;
import javafx.geometry.Insets;
import javafx.scene.SubScene;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.paint.Color;
import view.JavaFXView;

/**
 * Class implemented in JavaFX that make the sub-scene of the game where the tank moves.
 * The class extends the JavaFX's class SubScene.
 *
 */
public final class GameSubScene extends SubScene {

    // Scene Magic Numbers.
    private static final double SCENE_WIDTH = JavaFXView.STAGE_DIMESNION / 1.27;
    private static final double SCENE_HEIGHT = JavaFXView.STAGE_DIMESNION / 1.27;

    // The controller of the game.
    private Controller controller;
    // The root of the scene.
    private AnchorPane root;

    /**
     * The constructor of the sub-scene.
     * 
     * @param controller the controller of the game.
     */
    public GameSubScene(final Controller controller) {
        super(new AnchorPane(), SCENE_WIDTH, SCENE_HEIGHT);
        this.controller = controller;
        this.root = (AnchorPane) getRoot();
        init();
    }

    /**
     * Initialize the sub-scene.
     */
    private void init() {
        setFill(Color.BLACK);
        setRootBackground();
    }

    /**
     * This method set the root background.
     */
    private void setRootBackground() {
        BackgroundFill backgroundFill = new BackgroundFill(Color.BLACK, CornerRadii.EMPTY, Insets.EMPTY);
        Background background = new Background(backgroundFill);
        root.setBackground(background);
    }

    /**
     * Render the sub-scene.
     */
    public void render() {
        
    }

}
