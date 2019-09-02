package view;

import enums.GameScene;

/**
 * The interface for the view.
 */
public interface View {

    /**
     * Method that initialize the stage.
     */
    void initWindow();

    /**
     * Method that load the specified scene.
     * 
     * @param scene the scene to be loaded.
     */
    void loadScene(GameScene scene);

    /**
     * Method that show the main window.
     */
    void showWindow();

    /**
     * Method that render the current scene.
     */
    void renderCurrentScene();

}
