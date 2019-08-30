package view;

import controller.Controller;
import controller.file.FileController;
import controller.file.FileControllerImpl;
import enums.GameScene;
import enums.Sprite;
import javafx.stage.Stage;
import view.gameover.GameOverScene;
import view.mainmenu.MainMenuScene;
import view.transitions.Transition1PScene;
import view.transitions.Transition2PScene;
import view.transitions.TransitionConstructionScene;

/**
 * Class that implements the view with JavaFX.
 */
public final class JavaFXView implements View {

    /**
     * Window dimensions. WIDTH = HEIGHT.
     * All the game dimensions depends on this value.
     */
    public static final double STAGE_DIMESNION = 500.0;

    // Title of the window.
    private static final String TITLE = "Battle City";

    // The main stage.
    private Stage myStage;

    // The controller of the game.
    private Controller controller;

    // The file controller.
    private FileController fc;

    /**
     * The constructor method of the view.
     * 
     * @param myStage main window.
     * @param controller the controller of the game.
     */
    public JavaFXView(final Stage myStage, final Controller controller) {
        this.myStage = myStage;
        this.controller = controller;
        fc = new FileControllerImpl();
    }

    @Override
    public void initWindow() {
        myStage.setTitle(TITLE);
        myStage.getIcons().add(fc.getImage(Sprite.PLAYER_TANK_YELLOW)); // Icon.
        myStage.setWidth(STAGE_DIMESNION);
        myStage.setHeight(STAGE_DIMESNION);
        myStage.setResizable(false); // No resize.
    }

    @Override
    public void loadScene(final GameScene scene) {

        switch (scene) {
        case MAIN_MENU_NEW:
            myStage.setScene(new MainMenuScene(controller, true, 0));
            break;
        case MAIN_MENU_OLD1:
            myStage.setScene(new MainMenuScene(controller, false, 0));
            break;
        case MAIN_MENU_OLD2:
            myStage.setScene(new MainMenuScene(controller, false, 1));
            break;
        case MAIN_MENU_OLD3:
            myStage.setScene(new MainMenuScene(controller, false, 2));
            break;
        case TRANSITION_STAGE_1P:
            myStage.setScene(new Transition1PScene(controller));
            break;
        case TRANSITION_STAGE_2P:
            myStage.setScene(new Transition2PScene(controller));
            break;
        case TRANSITION_CONSTRUCTION:
            myStage.setScene(new TransitionConstructionScene(controller));
            break;
        case GAME_OVER:
            myStage.setScene(new GameOverScene(controller));
            break;
        default:
            break;
        }

    }

    @Override
    public void showWindow() {
        myStage.show();
    }

}
