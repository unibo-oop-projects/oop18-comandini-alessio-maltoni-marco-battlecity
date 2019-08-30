package core;

/**
 * Interface for the game loop, the engine of the game.
 */
public interface GameLoop {

    /**
     * This method setup the game for the current level,
     * the current mode and the current players.
     */
    void setup();

    /**
     * This method starts the game after the setup.
     */
    void mainLoop();

    /**
     * This method process the input from the Keyboard.
     */
    void processInput();

    /**
     * This method update the game state.
     * 
     * @param elapsed time elapsed for respect the frame rate.
     */
    void updateGame(int elapsed);

    /**
     * This method render the view for each frame.
     */
    void render();

}
