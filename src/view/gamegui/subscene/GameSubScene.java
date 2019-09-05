package view.gamegui.subscene;

import java.util.List;

import controller.Controller;
import controller.file.FileController;
import controller.file.FileControllerImpl;
import core.LevelFactory;
import enums.Sprite;
import enums.Stage;
import enums.StageMap;
import javafx.geometry.Insets;
import javafx.scene.SubScene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import model.entities.Block;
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
    private static final double BLOCK_WIDTH = SCENE_WIDTH / 26;
    private static final double BLOCK_HEIGHT = SCENE_HEIGHT / 26;

    // The controller of the game.
    private Controller controller;
    // The file controller.
    private FileController fc;
    // The canvas of the scene.
    private Canvas myCanvas;
    // The root of the scene;
    private StackPane root;
    // The context of the canvas;
    private GraphicsContext gc;
    // The blocks list;
    private List<Block> blocks;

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
        this.myCanvas = new Canvas(SCENE_WIDTH, SCENE_HEIGHT);
        this.root.getChildren().add(this.myCanvas);
        gc = myCanvas.getGraphicsContext2D();
        init();
    }

    /**
     * Initialize the sub-scene.
     */
    private void init() {
        setFill(Color.BLACK);
        blocks = LevelFactory.getLevel(Stage.LEVEL_01).getMap();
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
        gc.clearRect(0, 0, SCENE_HEIGHT, SCENE_HEIGHT);
        blocks.forEach((block) -> {
             gc.drawImage(fc.getSprite(block.getSprite()), block.getActualPosition().getX() * BLOCK_WIDTH,
                     block.getActualPosition().getY() * BLOCK_HEIGHT, BLOCK_WIDTH, BLOCK_HEIGHT);
        });
    }

}
