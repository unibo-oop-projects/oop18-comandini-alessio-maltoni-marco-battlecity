package controller;

import java.util.List;

import controller.input.InputController;
import enums.GameMode;
import enums.GameScene;
import enums.KeyInput;
import enums.Stage;
import model.entities.GameEntity;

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
    Stage getCurrentStage();

    /**
     * Getter method for the integer of the stage of the game.
     * 
     * @return the integer of the current stage of the game.
     */
    int getCurrentStageNumber();

    /**
     * Getter method for the maximum stage.
     * 
     * @return the maximum stage.
     */
    Stage getMaxStage();

    /**
     * Getter method for the minimum.
     * 
     * @return the minimum stage.
     */
    Stage getMinStage();

    /**
     * Method that initialize the controller.
     */
    void init();

    /**
     * Return true if the game is running, false otherwise.
     * 
     * @return true if the game is running, false otherwise.
     */
    boolean isGameRunning();

    /**
     * Method that notifies the controller when a key is pressed from the GUI.
     * 
     * @param keyPressed the key pressed.
     */
    void notifyKeyPressedEvent(KeyInput keyPressed);

    /**
     * Method that notifies the controller when a key is released from the GUI.
     * 
     * @param keyReleased the key released.
     */
    void notifyKeyReleasedEvent(KeyInput keyReleased);

    /**
     * Render the current scene.
     * 
     * @param gameEntities list of game entities
     */
    void renderScene(List<GameEntity> gameEntities);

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
     * Method that sets the input controllers of the players.
     * 
     *  @param inputControllers the controllers of the players.
     */
    void setInputControllers(List<InputController> inputControllers);

    /**
     * Set the next stage if exist.
     */
    void setNextStage();

    /**
     * Set the previous stage if exist.
     */
    void setPreviousStage();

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

}
