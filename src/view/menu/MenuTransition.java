package view.menu;

import enums.Fonts;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import utilities.FontUtility;
import view.mainwindow.MainWindowStage;

/**
 * This class create a Pane that display the message of Menu Transition between
 * the Main Menu and another Scene. The class extends the JavaFX's class VBox.
 * 
 * @author Marco Maltoni
 *
 */
public class MenuTransition extends VBox {

    // Contains the text to display.
    private String[] text;

    /**
     * Constructor method.
     * 
     * @param strings the text to display at the center of the Scene.
     */
    public MenuTransition(final String... strings) {
        text = strings;
        init();
    }

    /**
     * Method that initialize the Menu Transition with size, alignment, background
     * color and the text shown.
     */
    private void init() {
        setPrefSize(MainWindowStage.STAGE_DIMESNION, MainWindowStage.STAGE_DIMESNION);
        setAlignment(Pos.CENTER);
        createBackground();
        setText();
    }

    /**
     * Method that set the background of the Menu Transition.
     */
    private void createBackground() {
        BackgroundFill background_fill = new BackgroundFill(Color.GREY, CornerRadii.EMPTY, Insets.EMPTY);
        Background background = new Background(background_fill);
        setBackground(background);
    }

    /**
     * Method that set the text shown at the center of the menu transition. The text
     * is shown line by line.
     */
    private void setText() {
        for (final String s : text) {
            Text text = new Text(s);
            text.setFill(Color.BLACK);
            text.setFont(FontUtility.getInstance().getFont(Fonts.PRESS_START));
            text.setStyle("-fx-font-weight: bold; -fx-font-size: "
                    + Double.toString(MainWindowStage.STAGE_DIMESNION / 30.0) + ";");
            getChildren().add(text);
        }
    }

}
