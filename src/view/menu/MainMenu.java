package view.menu;

import java.util.ArrayList;
import java.util.List;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import view.utility.FontUtility;
import view.utility.ImageUtility;
import view.window.MainWindow;

public class MainMenu {
	
	private BorderPane root;
	private List<MainMenuItem> items = new ArrayList<MainMenuItem>();
	private int currentItem = 0;
	
	public MainMenu() {
		root = new BorderPane();
		root.setPrefSize(MainWindow.STAGE_WIDTH, MainWindow.STAGE_WIDTH);
		
        // Set the background of the node
        BackgroundFill background_fill = new BackgroundFill(Color.BLACK,CornerRadii.EMPTY, Insets.EMPTY);
        Background background = new Background(background_fill); 
        root.setBackground(background);
        
        createTop();
        createCenter();
        createBottom();
	}
	
	private void createTop() {
		VBox vBox = new VBox(10.0);
		vBox.setAlignment(Pos.CENTER_LEFT);
		vBox.setPadding(new Insets(30.0, 0.0, 0.0, 30.0));
		
		Text score = new Text("I-     00 " + " HI- 20000");
		score.setFill(Color.WHITE);
		score.setFont(FontUtility.getInstance().getPrStartFont());
		score.setStyle("-fx-font-size: 20");
		
		vBox.getChildren().addAll(score);
		root.setTop(vBox);
	}
	
	private void createCenter() {
		VBox vBoxCenter = new VBox(10.0);
		vBoxCenter.setAlignment(Pos.CENTER);
		VBox vBoxMenuItem = new VBox(10.0);
		vBoxMenuItem.setAlignment(Pos.CENTER);
		vBoxMenuItem.setPadding(new Insets(30.0, 0.0, 0.0, 160.0));

		ImageView ivMainTitle = new ImageView(ImageUtility.getInstance().getMainTitleImage());
		ivMainTitle.setFitWidth(450.0);
		ivMainTitle.setFitHeight(150.0);
		
		MainMenuItem mi1 = new MainMenuItem(ImageUtility.getInstance().getNormalYellowTankRightImage(), "1 PLAYER", FontUtility.getInstance().getPrStartFont());
		MainMenuItem mi2 = new MainMenuItem(ImageUtility.getInstance().getNormalYellowTankRightImage(), "2 PLAYERS", FontUtility.getInstance().getPrStartFont());
		MainMenuItem mi3 = new MainMenuItem(ImageUtility.getInstance().getNormalYellowTankRightImage(), "CONTRUCTION", FontUtility.getInstance().getPrStartFont());
		mi1.setActive(true);
		items.add(mi1);
		items.add(mi2);
		items.add(mi3);
		
		vBoxMenuItem.getChildren().addAll(items);
		vBoxCenter.getChildren().addAll(ivMainTitle, vBoxMenuItem);
		root.setCenter(vBoxCenter);
	}
	
	private void createBottom() {
		VBox vBox = new VBox(10.0);
		vBox.setAlignment(Pos.CENTER);
		vBox.setPadding(new Insets(0.0, 0.0, 30.0, 0.0));
		
		Text company = new Text("namcot");
		company.setFont(FontUtility.getInstance().getNamcoFont());
		company.setFill(Color.RED);
		company.setStyle("-fx-font-weight: bold; -fx-font-size: 25;");
		
		Text copiright = new Text("© 1980 1985 NAMCO LTD.");
		copiright.setFill(Color.WHITE);
		copiright.setFont(FontUtility.getInstance().getPrStartFont());
		copiright.setStyle("-fx-font-weight: bold; -fx-font-size: 20;");
		
		Text rights = new Text("ALL RIGHTS RESERVED");
		rights.setFill(Color.WHITE);
		rights.setFont(FontUtility.getInstance().getPrStartFont());
		rights.setStyle("-fx-font-weight: bold; -fx-font-size: 20;");
		
		vBox.getChildren().addAll(company, copiright, rights);
		root.setBottom(vBox);
	}
	
	private void setSceneKeyPressed(final Scene scene) {
		scene.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.UP) {
                if (currentItem > 0) {
                    items.get(currentItem).setActive(false);
                    items.get(--currentItem).setActive(true);
                }
            }

            if (event.getCode() == KeyCode.DOWN) {
                if (currentItem < items.size() - 1) {
                	items.get(currentItem).setActive(false);
                	items.get(++currentItem).setActive(true);
                }
            }

            if (event.getCode() == KeyCode.ENTER) {
            	items.get(currentItem).activate();
            }
        });
	}
	
	public Scene getMainMenuScene() {
		Scene scene = new Scene(root);
		setSceneKeyPressed(scene);
		return scene;
	}

}
