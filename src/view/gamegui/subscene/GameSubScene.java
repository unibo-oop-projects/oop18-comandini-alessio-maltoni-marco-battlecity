package view.gamegui.subscene;

import java.util.List;

import controller.Controller;
import controller.file.FileController;
import controller.file.FileControllerImpl;
import core.LevelFactoryUtils;
import javafx.geometry.Insets;
import javafx.scene.SubScene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import model.entities.Block;
import model.entities.GameEntity;
import view.GameSceneInterface;
import view.JavaFXView;

/**
 * Class implemented in JavaFX that make the sub-scene of the game where the tank moves.
 * The class extends the JavaFX's class SubScene.
 *
 */
public final class GameSubScene extends SubScene implements GameSceneInterface {

    // Scene Magic Numbers.
    private static final double SCENE_WIDTH = JavaFXView.STAGE_DIMESNION / 1.27;
    private static final double SCENE_HEIGHT = JavaFXView.STAGE_DIMESNION / 1.27;
    private static final double UNITY_WIDTH = SCENE_WIDTH / 26;
    private static final double UNITY_HEIGHT = SCENE_HEIGHT / 26;

    // The controller of the game.
    private final Controller controller;
    // The file controller.
    private final FileController fc;
    // The root of the scene;
    private final StackPane root;
    // The context of the canvas;
    private final GraphicsContext gc;

    /**
     * The constructor of the sub-scene.
     * 
     * @param controller the controller of the game.
     */
    public GameSubScene(final Controller controller) {
        super(new StackPane(), SCENE_WIDTH, SCENE_HEIGHT);
        this.controller = controller;
        this.fc = new FileControllerImpl();
        this.root = (StackPane) getRoot();
        final Canvas myCanvas = new Canvas(SCENE_WIDTH, SCENE_HEIGHT);
        this.root.getChildren().add(myCanvas);
        gc = myCanvas.getGraphicsContext2D();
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
        final BackgroundFill backgroundFill = new BackgroundFill(Color.BLACK, CornerRadii.EMPTY, Insets.EMPTY);
        final Background background = new Background(backgroundFill);
        root.setBackground(background);
    }

    @Override
    public void render(final List<GameEntity> gameEntities) {
        gc.clearRect(0, 0, SCENE_HEIGHT, SCENE_HEIGHT);
        gameEntities.forEach((e) -> {
            final double eWidth = e.getDimension().getWidth() * UNITY_WIDTH;
            final double eHeight = e.getDimension().getHeight() * UNITY_HEIGHT;
             gc.drawImage(fc.getSprite(e.getSprite()), e.getActualPosition().getX() * UNITY_WIDTH,
                     e.getActualPosition().getY() * UNITY_HEIGHT, eWidth, eHeight);
        });
    }

}
