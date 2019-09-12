package controller;

import java.util.List;
import java.util.Queue;

import enums.GameMode;
import enums.GameScene;
import enums.Stage;
import model.command.Command;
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
     * Method that notify a command to the first player.
     * 
     * @param command the command to notify.
     */
    void notifyCommandPlayerOne(Command command);

    /**
     * Method that notify a command to the second player.
     * 
     * @param command the command to notify.
     */
    void notifyCommandPlayerTwo(Command command);

    /**
     * Render the current scene.
     * 
     * @param gameEntities list of game entities
     */
    void renderScene(List<GameEntity> gameEntities);

    /**
     * Setter method for the lists of commands of the game.
     * 
     * @param commandList the lists of commands.
     */
    void setCommandList(List<Queue<Command>> commandList);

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
