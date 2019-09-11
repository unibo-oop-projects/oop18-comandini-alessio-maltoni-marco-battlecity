package core;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.logging.Logger;

import controller.Controller;
import enums.GameMode;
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
    private static final Logger LOGGER = Logger.getLogger("GameLoop");
    private final GameSession session;
    private final World world;
    private final List<Queue<Command>> playersCommands;

    /**
     * The constructor method.
     * 
     * @param controller the controller of the game.
     */
    public GameLoopImpl(final Controller controller) {
        this.controller = controller;
        this.world = new World();
        playersCommands = new ArrayList<Queue<Command>>();
        final Queue<Level> levels = new LinkedList<>();
        levels.add(LevelFactoryUtils.getLevel(controller.getStage()));
        if (controller.getGameMode().equals(GameMode.ONE_PLAYER)) {
            playersCommands.add(new LinkedList<Command>());
        } else if (controller.getGameMode().equals(GameMode.TWO_PLAYER)) {
            playersCommands.add(new LinkedList<Command>());
            playersCommands.add(new LinkedList<Command>());
        }
        this.session = new GameSession(this.world, levels, this.playersCommands);
    }

    @Override
    public void setup() {
        controller.setGameScene(GameScene.GAME_GUI);
       
        controller.setCommandList(playersCommands);
        this.session.nextLevelSetup();
    }

    @Override
    public void run() {
        mainLoop();
    }

    @Override
    public void mainLoop() {
        long lastTime = System.currentTimeMillis();
        while (controller.isGameRunning()) {
            final long current = System.currentTimeMillis();
            final int elapsed = (int) (current - lastTime);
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
            } catch (final Exception e) {
                System.out.println("ERROR IN WAIT NEXT FRAME METHOD.");
            }
        }
    }

    @Override
    public void processInput() {
        // LOGGER.log(Level.INFO, "..process input..");
    }

    @Override
    public void updateGame(final int elapsed) {
        // LOGGER.log(Level.INFO, "..update game: elapsed " + elapsed);

//        if (this.session.isLevelFinished()) { // TODO notifica alla view del livello cambiato
//            if (this.session.hasOtherLevel()) {
//                this.session.nextLevelSetup();
//            }
            this.world.updateState();
            this.session.populateOfEnemy();
            this.session.updateAI();
     //   }

    }

    @Override
    public void render() {
        controller.renderScene(world.getWorldEntity());
    }

}
