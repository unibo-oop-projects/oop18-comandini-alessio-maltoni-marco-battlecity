package application;

import javafx.application.Application;
import javafx.stage.Stage;
import view.menu.MainMenu;
import view.window.MainWindow;

/**
 * Main Class of the application.
 * 
 * @author Marco Maltoni
 *
 */
public class BattleCity extends Application {
	
	/**
	 * Main method.
	 * @param args
	 */
	public static void main(final String[] args) {
		launch(args);		
	}

	@Override
	public void start(final Stage primaryStage) throws Exception {
		// Set the Main Window.
		MainWindow mw = new MainWindow(primaryStage);
		mw.show();
		// Set the Main Menu.
		MainMenu mm = new MainMenu();
		mw.setScene(mm.getMainMenuScene());
	}
	
	

}
