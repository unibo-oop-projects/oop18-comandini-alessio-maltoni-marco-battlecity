package core;

import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

import enums.Sprite;
import model.MovementImpl;
import model.Player;
import model.PlayerImpl;
import model.PositionImpl;
import model.World;
import model.command.Command;
import model.entities.GameEntity;

public class GameSession {

    final private World world;
    final private Queue<Level> levels;

    /**
     * Setup a new game session used by game loop
     * 
     * @param levels of the game taken from levelFile
     * @param player a list of player setted from the menu
     */
    public GameSession(final Queue<Level> levels, final List<Queue<Command>> playerCommands) {
        this.levels = levels;
        final List<Player> player = new ArrayList<>();
        playerCommands.stream().forEach(commands -> player
                .add(new PlayerImpl(2, commands, new PositionImpl(), new MovementImpl(), Sprite.PLAYER_TANK_YELLOW)));
        this.world = new World(player);
    }

    /**
     * Setup current level
     */
    public void nextLevelSetup() {
        if (this.hasOtherLevel()) {
            final Level current = levels.poll();
            this.world.setup(current.getMap(), current.getEnemy());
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
     * 
     * @return list of game entities now in game for rendering pourpose
     */
    public List<GameEntity> getGameEntities() {
        return world.getWorldEntity();
    }

}
