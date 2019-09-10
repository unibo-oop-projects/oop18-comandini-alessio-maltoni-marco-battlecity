package view.transitions;

import java.util.Arrays;

import controller.file.FileController;
import controller.file.FileControllerImpl;
import enums.GameFont;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import view.JavaFXView;

/**
 * This class create a Panel that display the message of the Transition between
 * two scenes. The class extends the JavaFX's class VBox.
 */
public final class TransitionPanel extends VBox {

    // Magic Numbers.
    private static final double TRANSITION_TEXT_FONT_SIZE = JavaFXView.STAGE_DIMESNION / 25.0;
    private static final double TRANSITION_PREF_WIDTH = JavaFXView.STAGE_DIMESNION;
    private static final double TRANSITION_PREF_HEIGHT = JavaFXView.STAGE_DIMESNION;

    // Contains the text to display.
    private final String[] text;
    // The file controller.
    private final FileController fc;

    /**
     * Constructor method.
     * @param strings the text to display at the center of the Scene. Line per line.
     */
    public TransitionPanel(final String... strings) {
        text = Arrays.copyOf(strings, strings.length);
        fc = new FileControllerImpl();
        init();
    }

    /*
     * Method that initialize the Menu Transition with size, alignment, background
     * color and the text shown.
     */
    private void init() {
        setPrefSize(TRANSITION_PREF_WIDTH, TRANSITION_PREF_HEIGHT);
        setAlignment(Pos.CENTER);
        createBackground();
        setText();
    }

    /*
     * Method that set the background of the Menu Transition.
     */
    private void createBackground() {
        final BackgroundFill backgroundFill = new BackgroundFill(Color.GREY, CornerRadii.EMPTY, Insets.EMPTY);
        final Background background = new Background(backgroundFill);
        setBackground(background);
    }

    /*
     * Method that set the text shown at the center of the menu transition. The text
     * is shown line by line.
     */
    private void setText() {
        for (final String s : text) {
            final Text text = new Text(s);
            text.setFill(Color.BLACK);
            text.setFont(fc.getFont(GameFont.PRESS_START));
            text.setStyle("-fx-font-weight: bold; -fx-font-size: "
                    + Double.toString(TRANSITION_TEXT_FONT_SIZE) + ";");
            getChildren().add(text);
        }
    }

}
