package core;

import controller.Controller;

/**
 * The Game Loop class. The game run here.
 */
public class GameLoopImpl implements GameLoop {

    // The game session for the actual level, mode and players. 
    private GameSession session;
    // The controller of the game.
    private Controller controller;

    /**
     * The constructor method.
     * 
     * @param controller the controller of the game.
     */
    public GameLoopImpl(final Controller controller) {
        this.controller = controller;
    }

    @Override
    public void setup() {
        // TODO Auto-generated method stub

    }

    @Override
    public void mainLoop() {
        // TODO Auto-generated method stub

    }

    @Override
    public void processInput() {
        // TODO Auto-generated method stub

    }

    @Override
    public void updateGame(final int elapsed) {
        // TODO Auto-generated method stub

    }

    @Override
    public void render() {
        // TODO Auto-generated method stub

    }

}
