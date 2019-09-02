package core;

/**
 * Class that control all the game mechanism.
 *
 */
public interface GameLoop {
    /**
     * Initialize all the parts of the game.
     */
    void setup();

    /**
     * Principal loop where logic of the game are selected.
     */
    void mainLoop();

    /**
     * Process input of the Players and AI.
     */
    void processInput();

    /**
     * update the current state of all game entities in the world.
     * 
     * @param elapsed used to syncronize the game to a given FPS
     */
    void updateGame(int elapsed);

    /**
     * Render the entities from the world.
     */
    void render();

}
