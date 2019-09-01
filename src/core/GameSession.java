package core;

import java.util.List;
import java.util.Queue;
import java.util.stream.Collectors;

import model.Enemy;
import model.Player;
import model.World;
import model.command.Command;
import model.entities.Tank;
import model.entities.TankImpl;

/**
 * Game session manage current session of game, his player, levels.
 */
public class GameSession {

    private static final int DEFAUL_SIMULTANEOUS_TANK = 3;
    private final World world;
    private final Queue<Level> levels;
    private final List<Player> players;
    private Level currentLevel;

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
    }

    /**
     * Setup next level setting up players in start position.
     */
    public void nextLevelSetup() {
        if (hasOtherLevel()) {
            currentLevel = levels.poll();
            this.players.stream().forEach(p -> p.initializeTankPosition()); // Initialize tank Player position
            this.world.setup(players.stream().map(Player::getTank).collect(Collectors.toList()), currentLevel.getMap());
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
//                && world.getWorldEntity().stream().filter(e -> e instanceof TankImpl).count() <= this.players.stream()
//                        .filter(p -> p.getLife() < 0).count(); // Se il mondo contiene altri tank oltre a quelli dei player

    }

    public final void populateOfEnemy() {
        if (this.world.getEnemy().size() < DEFAUL_SIMULTANEOUS_TANK || !this.currentLevel.getEnemy().isEmpty()) {
            this.world.addEnemy(EnemyFactory.getEnemy(currentLevel.getEnemy().poll()));
        }
    }

 
}