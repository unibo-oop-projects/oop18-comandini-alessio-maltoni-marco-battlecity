package view.menu;

import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import view.mainwindow.MainWindowStage;

/**
 * Class for the Main Menu. Implemented in JavaFX. The class extends the
 * JavaFX's class Scene.
 * 
 * @author Marco Maltoni
 *
 */
public class MainMenuScene extends Scene {

    // Field that store the current item selected in the menu.
    private int currentItem = 0;
    // Field that store if the menu is in transition or not.
    private boolean onTransition = false;
    // Field that store the root of the menu scene.
    private Parent root;

    /**
     * Constructor of the class.
     */
    public MainMenuScene() {
        super(new MainMenuPanel(), MainWindowStage.STAGE_DIMESNION, MainWindowStage.STAGE_DIMESNION);
        setSceneKeyPressed();
        root = getRoot();
    }

    /**
     * Set the behavior of the menu when a key is pressed.
     */
    private void setSceneKeyPressed() {
        setOnKeyPressed(event -> {
            // Up Arrow Key.
            if (event.getCode() == KeyCode.UP) {
                if (currentItem > 0 && root == getRoot()) {
                    ((MainMenuPanel) getRoot()).getMenuItems().get(currentItem).setActive(false);
                    ((MainMenuPanel) getRoot()).getMenuItems().get(--currentItem).setActive(true);
                }
            }
            // Down Arrow Key.
            if (event.getCode() == KeyCode.DOWN && root == getRoot()) {
                if (currentItem < ((MainMenuPanel) getRoot()).getMenuItems().size() - 1) {
                    ((MainMenuPanel) getRoot()).getMenuItems().get(currentItem).setActive(false);
                    ((MainMenuPanel) getRoot()).getMenuItems().get(++currentItem).setActive(true);
                }
            }
            // Enter Key.
            if (event.getCode() == KeyCode.ENTER) {
                if (onTransition) {
                    // Return from a transition.
                    setRoot(root);
                    onTransition = false;
                } else {
                    // Pass in a transition.
                    if (currentItem == 0) {
                        setRoot(new MenuTransition("STAGE 1"));
                        onTransition = true;
                    } else if (currentItem == 1) {
                        setRoot(new MenuTransition(" 2 PLAYERS MODE ", "NOT IMPLEMENTED"));
                        onTransition = true;
                    } else if (currentItem == 2) {
                        setRoot(new MenuTransition("CONSTRUCTION MODE", "NOT IMPLEMENTED"));
                        onTransition = true;
                    }
                }
            }
        });
    }

}
