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

/**
 * Class for the main menu.
 * Implemented in JavaFX.
 * 
 * @author Marco Maltoni
 *
 */
public class MainMenu {
	
	private BorderPane root;
	private List<MainMenuItem> items = new ArrayList<MainMenuItem>();
	private int currentItem = 0;
	
	/**
	 * Constructor of the class.
	 */
	public MainMenu() {
		root = new BorderPane();
		root.setPrefSize(MainWindow.STAGE_WIDTH, MainWindow.STAGE_WIDTH);
		
        // Set the background of the node.
        BackgroundFill background_fill = new BackgroundFill(Color.BLACK, CornerRadii.EMPTY, Insets.EMPTY);
        Background background = new Background(background_fill); 
        root.setBackground(background);
        
        // Create the Main Menu from steps.
        createTop();
        createCenter();
        createBottom();
	}
	
	/**
	 * Method that creates the top of the Main Menu.
	 */
	private void createTop() {
		// Set the layout.
		VBox vBox = new VBox(10.0);
		vBox.setAlignment(Pos.CENTER_LEFT);
		vBox.setPadding(new Insets(30.0, 0.0, 0.0, 30.0));
		
		// Set the text.
		Text score = new Text("I-     00 " + " HI- 20000");
		score.setFill(Color.WHITE);
		score.setFont(FontUtility.getInstance().getPrStartFont());
		score.setStyle("-fx-font-size: 20");
		
		vBox.getChildren().addAll(score);
		root.setTop(vBox);
	}
	
	/**
	 * Method that creates the center of the Main Menu.
	 */
	private void createCenter() {
		// Set the layout.
		VBox vBoxCenter = new VBox(10.0);
		vBoxCenter.setAlignment(Pos.CENTER);
		VBox vBoxMenuItem = new VBox(10.0);
		vBoxMenuItem.setAlignment(Pos.CENTER);
		vBoxMenuItem.setPadding(new Insets(30.0, 0.0, 0.0, 160.0));
		
		// Set the main image.
		ImageView ivMainTitle = new ImageView(ImageUtility.getInstance().getMainTitleImage());
		ivMainTitle.setFitWidth(450.0);
		ivMainTitle.setFitHeight(150.0);
		
		// Set the items of the menu.
		MainMenuItem mi1 = new MainMenuItem(ImageUtility.getInstance().getTankNormalYellowRightImage(), "1 PLAYER", FontUtility.getInstance().getPrStartFont());
		MainMenuItem mi2 = new MainMenuItem(ImageUtility.getInstance().getTankNormalYellowRightImage(), "2 PLAYERS", FontUtility.getInstance().getPrStartFont());
		MainMenuItem mi3 = new MainMenuItem(ImageUtility.getInstance().getTankNormalYellowRightImage(), "CONTRUCTION", FontUtility.getInstance().getPrStartFont());
		mi1.setActive(true);
		items.add(mi1);
		items.add(mi2);
		items.add(mi3);
		
		vBoxMenuItem.getChildren().addAll(items);
		vBoxCenter.getChildren().addAll(ivMainTitle, vBoxMenuItem);
		root.setCenter(vBoxCenter);
	}
	
	/**
	 * Method that creates the bottom of the Main Menu.
	 */
	private void createBottom() {
		// Set the layout.
		VBox vBox = new VBox(10.0);
		vBox.setAlignment(Pos.CENTER);
		vBox.setPadding(new Insets(0.0, 0.0, 30.0, 0.0));
		
		// Set the company text.
		Text company = new Text("namcot");
		company.setFont(FontUtility.getInstance().getNamcoFont());
		company.setFill(Color.RED);
		company.setStyle("-fx-font-weight: bold; -fx-font-size: 25;");
		
		// Set the copyright text.
		Text copyright = new Text("© 1980 1985 NAMCO LTD.");
		copyright.setFill(Color.WHITE);
		copyright.setFont(FontUtility.getInstance().getPrStartFont());
		copyright.setStyle("-fx-font-weight: bold; -fx-font-size: 20;");
		
		// Set the rights text.
		Text rights = new Text("ALL RIGHTS RESERVED");
		rights.setFill(Color.WHITE);
		rights.setFont(FontUtility.getInstance().getPrStartFont());
		rights.setStyle("-fx-font-weight: bold; -fx-font-size: 20;");
		
		vBox.getChildren().addAll(company, copyright, rights);
		root.setBottom(vBox);
	}
	
	/**
	 * Set the behavior of the menu when a key is pressed.
	 * 
	 * @param scene
	 */
	private void setSceneKeyPressed(final Scene scene) {
		scene.setOnKeyPressed(event -> {
			// Up Arrow Key.
            if (event.getCode() == KeyCode.UP) {
                if (currentItem > 0) {
                    items.get(currentItem).setActive(false);
                    items.get(--currentItem).setActive(true);
                }
            }
            // Down Arrow Key.
            if (event.getCode() == KeyCode.DOWN) {
                if (currentItem < items.size() - 1) {
                	items.get(currentItem).setActive(false);
                	items.get(++currentItem).setActive(true);
                }
            }
            // Enter Key.
            if (event.getCode() == KeyCode.ENTER) {
            	items.get(currentItem).activate();
            }
        });
	}
	
	/**
	 * Create the scene from the root and returned.
	 * 
	 * @return the scene of the Main Menu.
	 */
	public Scene getMainMenuScene() {
		Scene scene = new Scene(root);
		setSceneKeyPressed(scene);
		return scene;
	}

}
