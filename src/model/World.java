package model;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import enums.Sprite;
import model.entities.Block;
import model.entities.Bullet;
import model.entities.GameEntity;
import model.entities.Tank;
import model.entities.TankImpl;
import model.entities.tankcomponents.ArmorComponent;

public class World {

    private static final double HEIGHT_BORDER = 130;
    private static final double WEIGHT_BORDER = 130;

    private List<Tank> playersTank;
    private List<Block> blocks;
    private List<Tank> enemyTank;
    private List<Bullet> bullets;

    /**
     * 
     */
    public World() {
        this.playersTank = new ArrayList<>();
        this.blocks = new ArrayList<>();
        this.enemyTank = new ArrayList<>();
        this.bullets = new ArrayList<>();
    }

    /**
     * 
     * @param list        a list of blocks that define the map in the world
     * @param playersTank a list of tank controlled by the players
     */
    public void setup(final List<Tank> playersTank, final List<Block> list) {
        this.playersTank = playersTank;
        this.blocks = list;
    }

    /**
     * 
     * @return a list of game entities for rendering and update purpose
     */
    public List<GameEntity> getWorldEntity() {
        return Stream.concat(Stream.concat(blocks.stream(), enemyTank.stream()),
                Stream.concat(playersTank.stream(), bullets.stream())).collect(Collectors.toList());
    }

    /**
     * Update the current state of all the game object in the game.
     */
    public void updateState() {
        this.getWorldEntity().stream().forEach(GameEntity::updateState);
    }

    public List<Tank> getEnemy() {
        return this.enemyTank;
    }

    public void addEnemy(Tank enemyTank) {
        this.enemyTank.add(enemyTank);
    }

}
