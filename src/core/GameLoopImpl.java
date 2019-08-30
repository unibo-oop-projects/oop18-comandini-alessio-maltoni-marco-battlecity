package core;

import java.util.logging.Level;
import java.util.logging.Logger;

import controller.Controller;
import enums.GameScene;
import javafx.application.Platform;

/**
 * The Game Loop class. The game run here.
 */
public final class GameLoopImpl implements GameLoop, Runnable {

    // Milliseconds that determinate frame per second.
    private static final long PERIOD = 20L; // 20ms = 50 frame per seconds.

    // The controller of the game.
    private Controller controller;
    private Logger logger = Logger.getLogger("GameLoop");

    /**
     * The constructor method.
     * 
     * @param controller the controller of the game.
     */
    public GameLoopImpl(final Controller controller) {
        this.controller = controller;
    }

    @Override
    public void setup() {
        controller.setGameScene(GameScene.GAME_GUI);
    }

    @Override
    public void run() {
        mainLoop();
    }

    @Override
    public void mainLoop() {
        long lastTime = System.currentTimeMillis();
        while (controller.isGameRunning()) {
            long current = System.currentTimeMillis();
            int elapsed = (int) (current - lastTime);
            processInput();
            updateGame(elapsed);
            render();
            waitForNextFrame(current);
            lastTime = current;
        }
    }

    /**
     * Method for the synch with the frame rate.
     * 
     * @param current the current time
     */
    private void waitForNextFrame(final long current) {
        long dt = System.currentTimeMillis() - current;
        if  (dt < PERIOD) {
            try {
                Thread.sleep(PERIOD - dt);
            } catch (final Exception ex) {
            }
        }
    }

    @Override
    public void processInput() {
        logger.log(Level.INFO, "..process input..");
    }

    @Override
    public void updateGame(final int elapsed) {
        logger.log(Level.INFO, "..update game: elapsed " + elapsed);
    }

    @Override
    public void render() {
        Platform.runLater(() -> controller.renderScene());
    }

}
