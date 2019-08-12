package view.window;

import javafx.scene.Scene;
import javafx.stage.Stage;
import view.utility.ImageUtility;

/**
 * Class for the main window implemented in JavaFX.
 * 
 * @author Marco Maltoni
 *
 */
public class MainWindow {
	
	// Window dimensions.
	public static final int STAGE_WIDTH = 600;
	public static final int STAGE_HEIGHT = 600;
	
	// Stage of the window
	private Stage myStage;
	
	/**
	 * Constructor of the window.
	 * 
	 * @param stage
	 */
	public MainWindow(final Stage stage) {
		this.myStage = stage;
		this.setUpStage();
	}
	
	/**
	 * Set up the stage.
	 */
	private void setUpStage() {
		myStage.setTitle("Battle City");
		myStage.getIcons().add(ImageUtility.getInstance().getNormalYellowTankRightImage()); // Icon.
		myStage.setWidth(STAGE_WIDTH);
		myStage.setHeight(STAGE_HEIGHT);
		myStage.setResizable(false); // No resizable.
	}
	
	/**
	 * Method that show the window.
	 */
	public void show() {
		myStage.show();
	}
	
	/**
	 * Method that set a new scene in the window.
	 * 
	 * @param scene
	 */
	public void setScene(final Scene scene) {
		myStage.setScene(scene);
	}

}
