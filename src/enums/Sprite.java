package enums;

/**
 * This Enumeration identifies a sprite stored on the disk and its path.
 */
public enum Sprite {

    /**
     * The image of the player base destroyed.
     */
    BASE_DESTROYED("base_destroyed.png"),
    /**
     * The image of the player base to be defended.
     */
    BASE("base.png"),
    /**
     * The image of a single Brick Block.
     */
    BLOCK_BRICK("block_brick.png"),
    /**
     * The image of a single Ice Block.
     */
    BLOCK_ICE("block_ice.png"),
    /**
     * The image of a single Steel Block.
     */
    BLOCK_STEEL("block_steel.png"),
    /**
     * The image of a single Tree Block.
     */
    BLOCK_TREE("block_tree.png"),
    /**
     * The image of a single Water Block.
     */
    BLOCK_WATER("block_water.png"),
    /**
     * The image of the bullet fired by player and enemies.
     */
    BULLET("bullet.png"),
    /**
     * The image of the enemy armor tank.
     */
    ENEMY_ARMOR_TANK("enemy_armor_tank.png"),
    /**
     * The image of the enemy fast tank.
     */
    ENEMY_FAST_TANK("enemy_fast_tank.png"),
    /**
     * The image of the enemy normal tank.
     */
    ENEMY_NORMAL_TANK("enemy_normal_tank.png"),
    /**
     * The image of the enemy power tank.
     */
    ENEMY_POWER_TANK("enemy_power_tank.png"),
    /**
     * The image of the main player tank. It is green and UP-directed.
     */
    PLAYER_TANK_GREEN("player_tank_green.png"),
    /**
     * The image of the main player tank. It is yellow and UP-directed.
     */
    PLAYER_TANK_YELLOW("player_tank_yellow.png");

    // The name which the image is stored on the disk with extension.
    private String imageName;
    // The path of the image on disk.
    private String path;
    // The first directory which the image is stored.
    private static final String DIR1 = "res";
    // The second directory which the image is stored.
    private static final String DIR2 = "sprites";
    // The file separator according the OS.
    private final String fileSeparator = System.getProperty("file.separator");

    /**
     * Constructor of the enumeration.
     * 
     * @param spriteName the name which the image is stored on the disk with
     *                  extension.
     */
    Sprite(final String spriteName) {
        this.imageName = spriteName;
        path = DIR1 + fileSeparator + DIR2 + fileSeparator + this.imageName;
    }

    /**
     * Getter method of the path of the Image.
     * 
     * @return the path of the image on disk.
     */
    public String getPath() {
        return path;
    }

}
