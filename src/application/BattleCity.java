package application;

import javafx.application.Application;
import javafx.stage.Stage;
import view.mainwindow.MainWindowStage;
import view.menu.MainMenuScene;

/**
 * Main Class of the application.
 * 
 * @author Marco Maltoni
 *
 */
public class BattleCity extends Application {

    /**
     * Main method.
     * 
     * @param args the arguments passed at the main.
     */
    public static void main(final String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) throws Exception {

        // Set the Main Window Stage.
        primaryStage = new MainWindowStage();
        primaryStage.show();

        // Set the Main Menu Scene.
        primaryStage.setScene(new MainMenuScene());
    }

}
