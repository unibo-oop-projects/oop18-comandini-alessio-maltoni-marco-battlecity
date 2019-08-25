package view.menu;

import java.util.ArrayList;
import java.util.List;

import enums.Fonts;
import enums.Sprite;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import utilities.FontUtility;
import utilities.ImageUtility;
import view.mainwindow.MainWindowStage;

/**
 * Class for the Main Menu Panel. Implemented in JavaFX. The class extends the
 * JavaFX's class BordePane.
 * 
 * @author Marco Maltoni
 *
 */
public class MainMenuPanel extends BorderPane {

    // Save the dimension of the stage. By this dimension depends all the layout.
    private static final double DIMENSION = MainWindowStage.STAGE_DIMESNION;
    // List of the menu items.
    private List<MainMenuItem> items;

    /**
     * Constructor for the main menu panel.
     */
    public MainMenuPanel() {
        items = new ArrayList<MainMenuItem>();
        setPrefSize(DIMENSION, DIMENSION);
        init();
    }

    /**
     * Method that create the Main Menu from steps.
     */
    private void init() {
        createBackground();
        createTop();
        createCenter();
        createBottom();
    }

    /**
     * Method that creates the background of the Main Menu.
     */
    private void createBackground() {
        BackgroundFill background_fill = new BackgroundFill(Color.BLACK, CornerRadii.EMPTY, Insets.EMPTY);
        Background background = new Background(background_fill);
        setBackground(background);
    }

    /**
     * Method that creates the top of the Main Menu.
     */
    private void createTop() {
        // Set the layout.
        VBox vBox = new VBox(DIMENSION / 60.0);
        vBox.setAlignment(Pos.CENTER_LEFT);
        vBox.setPadding(new Insets(DIMENSION / 20.0, 0.0, 0.0, DIMENSION / 20.0));

        // Set the text.
        Text score = new Text("I-     00 " + " HI- 20000");
        score.setFill(Color.WHITE);
        score.setFont(FontUtility.getInstance().getFont(Fonts.PRESS_START));
        score.setStyle("-fx-font-size: " + Double.toString(DIMENSION / 30.0));

        vBox.getChildren().addAll(score);
        setTop(vBox);
    }

    /**
     * Method that creates the center of the Main Menu.
     */
    private void createCenter() {
        // Set the layout.
        VBox vBoxCenter = new VBox(DIMENSION / 60.0);
        vBoxCenter.setAlignment(Pos.CENTER);
        VBox vBoxMenuItem = new VBox(10.0);
        vBoxMenuItem.setAlignment(Pos.CENTER);
        vBoxMenuItem.setPadding(new Insets(DIMENSION / 20.0, 0.0, 0.0, DIMENSION / 3.75));

        // Set the main image.
        ImageView ivMainTitle = new ImageView(ImageUtility.getInstance().getImage(Sprite.MAIN_TITLE));
        ivMainTitle.setFitWidth(DIMENSION / 1.3);
        ivMainTitle.setFitHeight(DIMENSION / 4);

        // Set the items of the menu.
        MainMenuItem mi1 = new MainMenuItem("1 PLAYER");
        MainMenuItem mi2 = new MainMenuItem("2 PLAYERS");
        MainMenuItem mi3 = new MainMenuItem("CONTRUCTION");
        mi1.setActive(true);
        items.add(mi1);
        items.add(mi2);
        items.add(mi3);

        vBoxMenuItem.getChildren().addAll(items);
        vBoxCenter.getChildren().addAll(ivMainTitle, vBoxMenuItem);
        setCenter(vBoxCenter);
    }

    /**
     * Method that creates the bottom of the Main Menu.
     */
    private void createBottom() {
        // Set the layout.
        VBox vBox = new VBox(DIMENSION / 60.0);
        vBox.setAlignment(Pos.CENTER);
        vBox.setPadding(new Insets(0.0, 0.0, DIMENSION / 20.0, 0.0));

        // Set the company text.
        Text company = new Text("namcot");
        company.setFont(FontUtility.getInstance().getFont(Fonts.NAMCO));
        company.setFill(Color.RED);
        company.setStyle("-fx-font-weight: bold; -fx-font-size: " + Double.toString(DIMENSION / 24.0) + ";");

        // Set the copyright text.
        Text copyright = new Text("© 1980 1985 NAMCO LTD.");
        copyright.setFill(Color.WHITE);
        copyright.setFont(FontUtility.getInstance().getFont(Fonts.PRESS_START));
        copyright.setStyle("-fx-font-weight: bold; -fx-font-size: " + Double.toString(DIMENSION / 30.0) + ";");

        // Set the rights text.
        Text rights = new Text("ALL RIGHTS RESERVED");
        rights.setFill(Color.WHITE);
        rights.setFont(FontUtility.getInstance().getFont(Fonts.PRESS_START));
        rights.setStyle("-fx-font-weight: bold; -fx-font-size: " + Double.toString(DIMENSION / 30.0) + ";");

        vBox.getChildren().addAll(company, copyright, rights);
        setBottom(vBox);
    }

    /**
     * Getter method for the list of the menu items.
     * 
     * @return the list of the menu items.
     */
    public List<MainMenuItem> getMenuItems() {
        return items;
    }
}
