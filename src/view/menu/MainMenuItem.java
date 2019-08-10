package view.menu;

import javafx.geometry.Pos;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;

public class MainMenuItem extends HBox {
	
	private ImageView iv;
	private Text text;
	
	public MainMenuItem(final Image image, final String string, final Font font) {
		super(15.0);
        setAlignment(Pos.CENTER_LEFT);
        iv = new ImageView(image);
        iv.setVisible(false);

        text = new Text(string);
        text.setFont(font);
		text.setFill(Color.WHITE);
		text.setStyle("-fx-font-weight: bold; -fx-font-size: 20;");

        getChildren().addAll(iv, text);
	}
	
	public void setActive(final boolean active) {
		iv.setVisible(active);
	}
	
	public void activate() {
		
	}

}