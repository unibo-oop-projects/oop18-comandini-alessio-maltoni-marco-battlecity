package core;

import java.util.List;
import java.util.Queue;
import java.util.logging.Level;
import java.util.logging.Logger;

import controller.Controller;
import enums.GameScene;
import model.World;
import model.command.Command;

/**
 * The Game Loop class. The game run here.
 */
public final class GameLoopImpl implements GameLoop, Runnable {

    // Milliseconds that determinate frame per second.
    private static final long PERIOD = 20L; // 20ms = 50 frame per seconds.

    // The controller of the game.
    private final Controller controller;
    private  Logger logger = Logger.getLogger("GameLoop");

    /**
     * The constructor method.
     * 
     * @param controller the controller of the game.
     */
    public GameLoopImpl(final Controller controller) {
        this.controller = controller;
    }

    private GameSession session;
    private World world;
    private Queue<Level> levels; // TODO initialize this field from the files readed in the level folder
    private List<Queue<Command>> playersCommands; // TODO attach the input of the player from the controller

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
          final  long current = System.currentTimeMillis();
          final  int elapsed = (int) (current - lastTime);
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
       final long dt = System.currentTimeMillis() - current;
        if (dt < PERIOD) {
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
        /*if (this.session.isLevelFinished()) {
            // TODO notifica alla view del livello cambiato
            if (this.session.hasOtherLevel()) {
                this.session.nextLevelSetup();
            }
            this.world.updateState();
            this.session.populateOfEnemy();
            this.session.updateAI();
        }*/
    }

    @Override
    public void render() {
        controller.renderScene();
    }

}
