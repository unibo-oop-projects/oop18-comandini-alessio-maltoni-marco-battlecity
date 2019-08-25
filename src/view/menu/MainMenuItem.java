package view.menu;

import enums.Fonts;
import enums.Sprite;
import javafx.geometry.Pos;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import utilities.FontUtility;
import utilities.ImageUtility;
import view.mainwindow.MainWindowStage;

/**
 * Class that create a new Main Menu Item whit a Tank image and a text.
 * Implemented in JavaFx. The class extends a JavaFX's class HBox.
 * 
 * @author Marco Maltoni
 *
 */
public class MainMenuItem extends HBox {

    // The ImageView for the tank image.
    private ImageView iv;
    // The text of the menu item.
    private Text text;

    /**
     * Constructor of the Main Menu Item.
     * 
     * @param string the string of the text to be displayed.
     */
    public MainMenuItem(final String string) {
        super(MainWindowStage.STAGE_DIMESNION / 40.0);
        setAlignment(Pos.CENTER_LEFT);

        // Set the image.
        iv = new ImageView(ImageUtility.getInstance().getImage(Sprite.PLAYER_TANK_YELLOW));
        iv.setRotate(90.0);
        iv.setFitWidth(MainWindowStage.STAGE_DIMESNION / 23);
        iv.setFitHeight(MainWindowStage.STAGE_DIMESNION / 24);
        iv.setVisible(false);

        // Set the text.
        text = new Text(string);
        text.setFont(FontUtility.getInstance().getFont(Fonts.PRESS_START));
        text.setFill(Color.WHITE);
        text.setStyle("-fx-font-weight: bold; -fx-font-size: " + Double.toString(MainWindowStage.STAGE_DIMESNION / 30.0)
                + ";");

        // Add image and text.
        getChildren().addAll(iv, text);
    }

    /**
     * Set the item active or non active.
     * 
     * @param active boolean parameter for the activation of the menu item. True =
     *               active, False = not active.
     */
    public void setActive(final boolean active) {
        iv.setVisible(active);
    }

}