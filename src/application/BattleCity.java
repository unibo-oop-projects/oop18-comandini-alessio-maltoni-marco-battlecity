package application;

import javafx.application.Application;
import javafx.stage.Stage;
import view.mainmenu.MainMenuScene;
import view.mainwindow.MainWindowStage;

/**
 * Main Class of the application.
 */
public final class BattleCity extends Application {

    private Stage myStage;

    /**
     * Main method.
     * 
     * @param args the arguments passed at the main.
     */
    public static void main(final String[] args) {
        launch(args);
    }

    @Override
    public void start(final Stage primaryStage) throws Exception {

        myStage = primaryStage;

        // Set the Main Window Stage.
        myStage = new MainWindowStage();
        myStage.show();

        // Set the Main Menu Scene.
        myStage.setScene(new MainMenuScene());
    }

}
