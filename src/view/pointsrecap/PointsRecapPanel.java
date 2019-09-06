package view.pointsrecap;

import controller.file.FileController;
import controller.file.FileControllerImpl;
import javafx.geometry.Insets;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.paint.Color;
import view.JavaFXView;

/**
 * This class create a Panel that display the points for the Points Recap Scene.
 * The class extends the JavaFX's class AnchorPane.
 */
public class PointsRecapPanel extends AnchorPane {

    // Magic Numbers.
    private static final double PANEL_PREF_WIDTH = JavaFXView.STAGE_DIMESNION;
    private static final double PANEL_PREF_HEIGHT = JavaFXView.STAGE_DIMESNION;

    // The file controller.
    private FileController fc;

    /**
     * Constructor method.
     */
    public PointsRecapPanel() {
        fc = new FileControllerImpl();
        init();
    }

    /**
     * Method that initialize the panel.
     */
    private void init() {
        setPrefSize(PANEL_PREF_WIDTH, PANEL_PREF_HEIGHT);
        createBackground();
    }

    /**
     * Method that set the background of the Scene.
     */
    private void createBackground() {
        BackgroundFill backgroundFill = new BackgroundFill(Color.BLACK, CornerRadii.EMPTY, Insets.EMPTY);
        Background background = new Background(backgroundFill);
        setBackground(background);
    }

}
