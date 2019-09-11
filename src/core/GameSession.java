package core;

import java.util.List;
import java.util.Queue;
import java.util.stream.Collectors;

import model.Player;
import model.PlayerFactory;
import model.World;
import model.command.Command;
import model.enemy.AiMAnagerImpl;
import model.enemy.DummyCommmandGenerator;
import model.enemy.EnemyFactory;
import model.enemy.AiManager;
import model.entities.Tank;
import model.entities.tankcomponents.InputComponent;

/**
 * Game session manage current session of game, his player, levels.
 */
public class GameSession {

    private static final int DEFAUL_SIMULTANEOUS_TANK = 3;
    private final World world;
    private final Queue<Level> levels;
    private final List<Player> players;
    private Level currentLevel;
    private final AiManager aiManager;

    /**
     * 
     * @param world           Game world where game entity interact
     * @param levels          queue of game level
     * @param playersCommands A list of command queue, inputs from players
     */

    public GameSession(final World world, final Queue<Level> levels, final List<Queue<Command>> playersCommands) {
        this.world = world;
        this.levels = levels;
        this.players = PlayerFactory.generate(playersCommands);
        this.aiManager = new AiMAnagerImpl();
    }

    /**
     * Setup next level setting up players in start position.
     */
    public void nextLevelSetup() {
        if (hasOtherLevel()) {
            currentLevel = levels.poll();
            this.players.stream().forEach(p -> p.initializeTankPosition()); // Initialize tank Player position
            this.world.setup(players.stream().map(Player::getTank).collect(Collectors.toList()), currentLevel.getMap());
            this.aiManager.resetAll();
        }
    }

    /**
     * 
     * @return true if the level Queue have an other level inside
     */
    public boolean hasOtherLevel() {
        return !levels.isEmpty();
    }

    /**
     * A method to know if current level has finish.
     * 
     * @return true if the level is finished
     */
    public final boolean isLevelFinished() {
        return this.currentLevel.getEnemy().isEmpty() || this.world.getEnemy().isEmpty();
    }

    /**
     * Method that populate the world of enemy if the current level have other enemy
     * and tank in the world aren't so much.
     */
    public final void populateOfEnemy() {
        if (this.world.getEnemy().size() < DEFAUL_SIMULTANEOUS_TANK && !this.currentLevel.getEnemy().isEmpty()) {
            final Tank temp = EnemyFactory.getEnemy(currentLevel.getEnemy().poll());
            temp.attach(
                    new InputComponent(aiManager.getNewEnemyAI(new DummyCommmandGenerator()).getCommandQueue(), temp));
            // TODO set default spawn position for every new tank.
            this.world.addEnemy(temp);
        }
    }

    /**
     * A method that update the current state of the game Artificial Intelligences.
     */
    public final void updateAI() {
        this.aiManager.generateAiCommands();
    }

}
