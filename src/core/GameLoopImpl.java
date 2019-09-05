package core;

import java.util.List;
import java.util.Queue;

import model.World;
import model.command.Command;
import model.enemy.AiMAnagerImpl;
import model.enemy.AiManager;;

/**
 * The Game Loop class. The game run here.
 */
public class GameLoopImpl implements GameLoop {

    private GameSession session;
    private World world;
    private Queue<Level> levels; // TODO initialize this field from the files readed in the level folder
    private List<Queue<Command>> playersCommands; // TODO attach the input of the player from the controller

    @Override
    public final void setup() {
        this.world = new World();
        this.session = new GameSession(world, levels, playersCommands);
        if (this.session.hasOtherLevel()) {
            this.session.nextLevelSetup();
        }
    }

    @Override
    public void mainLoop() {
        if (this.session.isLevelFinished()) {
            // TODO notifica alla view del livello cambiato
            if (this.session.hasOtherLevel()) {
                this.session.nextLevelSetup();
            }
        }
        updateGame(0); // TODO implements 60 fps gameloop

    }

    @Override
    public void processInput() {
        // TODO Auto-generated method stub

    }

    @Override
    public void updateGame(final int elapsed) {
        this.world.updateState();
        this.session.populateOfEnemy();
        this.session.updateAI();
    }

    @Override
    public void render() {
        // TODO Attach the view to render the model
    }

}
