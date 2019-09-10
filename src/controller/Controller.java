package controller;

import enums.GameMode;
import enums.GameScene;
import enums.Stage;

/**
 *  Interface for the controller of the game.
 */
public interface Controller {

    /**
     * Getter method for the selected mode of the game.
     * 
     * @return the selected mode of the game.
     */
    GameMode getGameMode();

    /**
     * Getter method for the stage of the game.
     * 
     * @return the current stage of the game.
     */
    Stage getStage();

    /**
     * Getter method for the integer of the stage of the game.
     * 
     * @return the integer of the current stage of the game.
     */
    int getStageNumber();

    /**
     * Method that initialize the controller.
     */
    void init();

    /**
     * Setter method for the mode of the game.
     * 
     * @param mode the mode of the game to be set.
     */
    void setGameMode(GameMode mode);

    /**
     * Setter method for the scene of the game.
     * 
     * @param scene the scene of the game to be set.
     */
    void setGameScene(GameScene scene);

    /**
     * Setter method for the level of the game.
     * 
     * @param stage the level of the game to be set.
     */
    void setStage(Stage stage);

    /**
     * Method that start the real game.
     */
    void startGame();

    /**
     * Method that stop the game.
     */
    void stopGame();

    /**
     * Render the current scene.
     */
    void renderScene();

    /**
     * Return true if the game is running, false otherwise.
     * 
     * @return true if the game is running, false otherwise.
     */
    boolean isGameRunning();
}
