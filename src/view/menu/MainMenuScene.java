package view.menu;

import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import view.window.MainWindowStage;

/**
 * Class for the main menu.
 * Implemented in JavaFX.
 * 
 * @author Marco Maltoni
 *
 */
public class MainMenuScene extends Scene {
	
	private int currentItem = 0;
	private boolean onTransition = false;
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
	 * 
	 * @param scene
	 */
	private void setSceneKeyPressed() {
		setOnKeyPressed(event -> {
			// Up Arrow Key.
            if (event.getCode() == KeyCode.UP) {
                if (currentItem > 0 && root == getRoot()) {
                    ((MainMenuPanel)getRoot()).getMenuItems().get(currentItem).setActive(false);
                    ((MainMenuPanel)getRoot()).getMenuItems().get(--currentItem).setActive(true);
                }
            }
            // Down Arrow Key.
            if (event.getCode() == KeyCode.DOWN && root == getRoot()) {
                if (currentItem < ((MainMenuPanel)getRoot()).getMenuItems().size() - 1) {
                	((MainMenuPanel)getRoot()).getMenuItems().get(currentItem).setActive(false);
                	((MainMenuPanel)getRoot()).getMenuItems().get(++currentItem).setActive(true);
                }
            }
            // Enter Key.
            if (event.getCode() == KeyCode.ENTER) {
            	if(onTransition) {
            		setRoot(root);
            		onTransition = false;
            	} else {
                	if(currentItem == 0) {
                		setRoot(new MenuTransition("STAGE 1"));
                		onTransition = true;
                	} else if(currentItem == 1) {
                		setRoot(new MenuTransition(" 2 PLAYERS MODE ","NOT IMPLEMENTED"));
                		onTransition = true;
                	} else if(currentItem == 2) {
                		setRoot(new MenuTransition("CONSTRUCTION MODE","NOT IMPLEMENTED"));
                		onTransition = true;
                	}
            	}
            }
        });
	}

}
