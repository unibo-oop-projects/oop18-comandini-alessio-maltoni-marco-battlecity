package model.enemy;

/**
 * An enumeration that represent all the enemy type in the game.
 *
 */
public enum Enemy {
    /**
     * Normal tank, the basic tank that move slow and fire slow.
     */
    NORMAL,
    /**
     * Power tank, tank that move slow but fire fast.
     */
    POWER,
    /**
     * Armored tank, tank that move slow fire fast and need 3 shoot to kill him.
     */
    ARMORED,
    /**
     * Fast tank, tank that move and fire fast.
     */
    FAST;

}
