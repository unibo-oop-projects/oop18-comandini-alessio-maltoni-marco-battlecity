package enums;

/**
 * This is the Enumeration for the scenes of the game.
 */
public enum GameScene {

    /**
     * The scene of the real game.
     */
    GAME_GUI,
    /**
     * The game over scene.
     */
    GAME_OVER,
    /**
     * The first main menu scene.
     */
    MAIN_MENU_NEW,
    /**
     * The main menu with no animation, created only
     * because 1P mode is not implemented yet.
     */
    MAIN_MENU_OLD1,
    /**
     * The main menu with no animation, created only
     * because 2P mode is not implemented yet.
     */
    MAIN_MENU_OLD2,
    /**
     * The main menu with no animation, created only
     * because Construction mode is not implemented yet.
     */
    MAIN_MENU_OLD3,
    /**
     * The scene that recapitulate the total points.
     */
    POINTS_RECAP,
    /**
     * The transition between main menu and construction mode.
     */
    TRANSITION_CONSTRUCTION,
    /**
     * The transition between games with 1 player.
     */
    TRANSITION_STAGE_1P,
    /**
     * The transition between games with 2 player.
     */
    TRANSITION_STAGE_2P;

}
