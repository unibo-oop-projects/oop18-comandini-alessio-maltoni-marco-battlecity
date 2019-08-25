package model;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import model.entities.Block;
import model.entities.Bullet;
import model.entities.GameEntity;
import model.entities.Tank;

public class World {

    private static final double HEIGHT_BORDER = 130;
    private static final double WEIGHT_BORDER = 130;

    private List<Tank> player;
    private List<Block> blocks;
    private List<Tank> enemyTank;
    private List<Bullet> bullets;

    /**
     * 
     * @param players a list of players on the game
     */
    public World(final List<Player> players) {
        players.stream().forEach(p -> player.add(p.getTank()));
    }

    /**
     * 
     * @param map   a list of blocks that define the map in the world
     * @param enemy a list of enemy in the map
     */
    public void setup(final List<Block> map, final List<Tank> enemy) {
        this.blocks = map;
        this.enemyTank = enemy;
    }

    /**
     * 
     * @return a list of game entities for rendering and update purpose
     */
    public List<GameEntity> getWorldEntity() {
        return Stream.concat(Stream.concat(blocks.stream(), enemyTank.stream()),
                Stream.concat(player.stream(), bullets.stream())).collect(Collectors.toList());
    }

    /**
     * Update the current state of all the game object in the game.
     */
    public void updateState() {
        this.getWorldEntity().stream().forEach(GameEntity::updateState);
    }

}
