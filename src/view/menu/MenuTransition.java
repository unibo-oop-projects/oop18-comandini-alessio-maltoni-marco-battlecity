package view.menu;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import view.utility.FontUtility;
import view.window.MainWindowStage;

public class MenuTransition extends VBox {
	
	public MenuTransition(final String... strings) {
		setPrefSize(MainWindowStage.STAGE_DIMESNION, MainWindowStage.STAGE_DIMESNION);
		setAlignment(Pos.CENTER);
		
        // Set the background of the node
        BackgroundFill background_fill = new BackgroundFill(Color.GREY, CornerRadii.EMPTY, Insets.EMPTY);
        Background background = new Background(background_fill); 
        setBackground(background);
		
		for(final String s : strings) {
			Text text = new Text(s);
			text.setFill(Color.BLACK);
			text.setFont(FontUtility.getInstance().getPrStartFont());
			text.setStyle("-fx-font-weight: bold; -fx-font-size: " + Double.toString(MainWindowStage.STAGE_DIMESNION/30.0) + ";");
			getChildren().add(text);
		}
	}
	
}
