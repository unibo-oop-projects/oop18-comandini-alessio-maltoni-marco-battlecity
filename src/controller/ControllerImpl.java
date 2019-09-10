package controller;

import controller.file.utilities.ResourceManager;
import core.GameLoop;
import core.GameLoopImpl;
import enums.GameMode;
import enums.GameScene;
import javafx.stage.Stage;
import view.JavaFXView;
import view.View;

/**
 * Implementation of the game's controller. This class can
 * set the level, the game mode, change scenes and start levels.
 */
public final class ControllerImpl implements Controller {

    private enums.Stage currentStage;
    private GameMode mode;
    private final Stage myStage;
    private View view;
    private Thread gameThread;
    private boolean gameRunning;

    /**
     * Constructor method for the Controller.
     * 
     * @param myStage the stage of the game.
     * 
     */
    public ControllerImpl(final Stage myStage) {
        this.myStage = myStage;
    }

    @Override
    public GameMode getGameMode() {
        return mode;
    }

    @Override
    public enums.Stage getStage() {
        return currentStage;
    }

    @Override
    public int getStageNumber() {
        return this.currentStage.getStageNumber();
    }

    @Override
    public void init() {
        ResourceManager.getInstance().loadAllFiles();
        view = new JavaFXView(myStage, this);
        mode = GameMode.INDEFINITE;
        gameThread = null;
        gameRunning = false;
        currentStage = enums.Stage.LEVEL_01;
        view.initWindow();
        this.setGameScene(GameScene.MAIN_MENU_NEW);
        view.showWindow();
    }

    @Override
    public void setGameMode(final GameMode mode) {
        this.mode = mode;
    }

    @Override
    public void setGameScene(final GameScene scene) {
        view.loadScene(scene);
    }

    @Override
    public void setStage(final enums.Stage stage) {
        this.currentStage = stage;
    }

    @Override
    public void startGame() {
        gameRunning = true;
        final GameLoop engine = new GameLoopImpl(this);
        engine.setup();
        gameThread = new Thread((GameLoopImpl) engine);
        gameThread.setName("GameLoop Thread");
        gameThread.start();
    }

    @Override
    public void renderScene() {
        view.renderCurrentScene();
    }

    @Override
    public void stopGame() {
        gameRunning = false;
    }

    @Override
    public boolean isGameRunning() {
        return gameRunning;
    }

}
