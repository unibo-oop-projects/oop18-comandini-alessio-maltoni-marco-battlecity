package view.mainwindow;

import enums.Sprite;
import javafx.stage.Stage;
import utilities.ImageUtility;

/**
 * Class for the main window implemented in JavaFX. The class extends Stage.
 * 
 * @author Marco Maltoni
 *
 */
public class MainWindowStage extends Stage {

    // Window dimensions. WIDTH = HEIGHT.
    // All the game dimensions depends on this value.
    public static final double STAGE_DIMESNION = 1000.0;

    /**
     * Constructor of the window.
     */
    public MainWindowStage() {
        init();
    }

    /**
     * Set up the stage.
     */
    private void init() {
        setTitle("Battle City");
        getIcons().add(ImageUtility.getInstance().getImage(Sprite.PLAYER_TANK_YELLOW)); // Icon.
        setWidth(STAGE_DIMESNION);
        setHeight(STAGE_DIMESNION);
        setResizable(false); // No resizable.
    }

}
