package controller;

import java.util.List;
import java.util.Queue;

import controller.file.utilities.ResourceManager;
import core.GameLoop;
import core.GameLoopImpl;
import enums.GameMode;
import enums.GameScene;
import javafx.stage.Stage;
import model.command.Command;
import model.entities.GameEntity;
import view.JavaFXView;
import view.View;

/**
 * Implementation of the game's controller. This class can
 * set the level, the game mode, change scenes and start levels.
 */
public final class ControllerImpl implements Controller {

    private enums.Stage currentStage;
    private GameLoop engine;
    private GameMode mode;
    private final Stage myStage;
    private View view;
    private Thread gameThread;
    private boolean gameRunning;
    private List<Queue<Command>> commandList;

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
    public enums.Stage getCurrentStage() {
        return currentStage;
    }

    @Override
    public int getCurrentStageNumber() {
        return this.currentStage.getStageNumber();
    }

    @Override
    public void init() {
        ResourceManager.getInstance().loadAllFiles();
        view = new JavaFXView(myStage, this);
        mode = GameMode.INDEFINITE;
        gameThread = null;
        gameRunning = false;
        commandList = null;
        currentStage = this.getMinStage();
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
        engine = new GameLoopImpl(this);
        engine.setup();
        gameThread = new Thread((GameLoopImpl) engine);
        gameThread.setName("GameLoop Thread");
        gameThread.start();
    }

    @Override
    public void renderScene(final List<GameEntity> gameEntities) {
        view.renderCurrentScene(gameEntities);
    }

    @Override
    public void stopGame() {
        gameRunning = false;
        if (gameThread != null && gameThread.isAlive()) {
            gameThread.interrupt();
            gameThread = null;
            engine = null;
        }
    }

    @Override
    public boolean isGameRunning() {
        return gameRunning;
    }

    @Override
    public void setCommandList(final List<Queue<Command>> commandList) {
        this.commandList = commandList;
    }

    @Override
    public void notifyCommandPlayerOne(final Command command) {
        if ((this.mode.equals(GameMode.ONE_PLAYER) || this.mode.equals(GameMode.TWO_PLAYER))
                && (commandList.size() == 1 || commandList.size() == 2)) {
            commandList.get(0).add(command);
        }
    }

    @Override
    public void notifyCommandPlayerTwo(final Command command) {
        if (this.mode.equals(GameMode.TWO_PLAYER) && commandList.size() == 2) {
            commandList.get(1).add(command);
        }
    }

    @Override
    public void setNextStage() {
        final int n = this.currentStage.getStageNumber() + 1;
        for (final enums.Stage s : enums.Stage.values()) {
            if (s.getStageNumber() == n) {
                this.currentStage = s;
                break;
            }
        }
    }

    @Override
    public void setPreviousStage() {
        final int n = this.currentStage.getStageNumber() - 1;
        for (final enums.Stage s : enums.Stage.values()) {
            if (s.getStageNumber() == n) {
                this.currentStage = s;
                break;
            }
        }
    }

    @Override
    public enums.Stage getMaxStage() {
        enums.Stage max = getMinStage();
        for (final enums.Stage s : enums.Stage.values()) {
            if (max.getStageNumber() < s.getStageNumber()) {
                max = s;
            }
        }
        return max;
    }

    @Override
    public enums.Stage getMinStage() {
        return enums.Stage.LEVEL_01;
    }

}
