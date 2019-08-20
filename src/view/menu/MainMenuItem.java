package view.menu;

import javafx.geometry.Pos;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import view.utility.FontUtility;
import view.utility.ImageUtility;
import view.window.MainWindowStage;

/**
 * Class that create a new Main Menu Item whit a 
 * Tank image and a text. Implemented in JavaFx.
 * 
 * @author Marco Maltoni
 *
 */
public class MainMenuItem extends HBox {
	
	private ImageView iv;
	private Text text;
	
	/**
	 * Constructor of the Main Menu Item.
	 * 
	 * @param image
	 * @param string
	 * @param font
	 */
	public MainMenuItem(final String string) {
		super(MainWindowStage.STAGE_DIMESNION/40.0);
        setAlignment(Pos.CENTER_LEFT);
        
        // Set the image.
        iv = new ImageView(ImageUtility.getInstance().getImage("player_tank.png"));
        iv.setRotate(90.0);
        iv.setFitWidth(MainWindowStage.STAGE_DIMESNION/23);
		iv.setFitHeight(MainWindowStage.STAGE_DIMESNION/24);
        iv.setVisible(false);
        
        // Set the text.
        text = new Text(string);
        text.setFont(FontUtility.getInstance().getFont("prstart.ttf"));
		text.setFill(Color.WHITE);
		text.setStyle("-fx-font-weight: bold; -fx-font-size: " + Double.toString(MainWindowStage.STAGE_DIMESNION/30.0) + ";");

        getChildren().addAll(iv, text);
	}
	
	/**
	 * Set the item active or non active.
	 * 
	 * @param active
	 */
	public void setActive(final boolean active) {
		iv.setVisible(active);
	}

}