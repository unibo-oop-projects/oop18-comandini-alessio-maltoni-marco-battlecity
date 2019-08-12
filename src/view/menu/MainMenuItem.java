package view.menu;

import javafx.geometry.Pos;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;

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
	 * Contructor of the Main Menu Item.
	 * 
	 * @param image
	 * @param string
	 * @param font
	 */
	public MainMenuItem(final Image image, final String string, final Font font) {
		super(15.0);
        setAlignment(Pos.CENTER_LEFT);
        
        // Set the image.
        iv = new ImageView(image);
        iv.setVisible(false);
        
        // Set the text.
        text = new Text(string);
        text.setFont(font);
		text.setFill(Color.WHITE);
		text.setStyle("-fx-font-weight: bold; -fx-font-size: 20;");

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
	
	/**
	 * Action when the item is activated.
	 * 
	 * @param active
	 */
	public void activate() {
		
	}

}