package view.window;

import javafx.scene.Scene;
import javafx.stage.Stage;
import view.utility.ImageUtility;

public class MainWindow {
	
	
	public static final int STAGE_WIDTH = 600;
	public static final int STAGE_HEIGHT = 600;
	private Stage myStage;
	
	public MainWindow(final Stage stage) {
		this.myStage = stage;
		this.setUpStage();
	}
	
	private void setUpStage() {
		myStage.setTitle("Battle City");
		myStage.getIcons().add(ImageUtility.getInstance().getNormalYellowTankRightImage());
		myStage.setWidth(STAGE_WIDTH);
		myStage.setHeight(STAGE_HEIGHT);
		myStage.setResizable(false);
	}
	
	public void show() {
		myStage.show();
	}
	
	public void setScene(final Scene scene) {
		myStage.setScene(scene);
	}

}
