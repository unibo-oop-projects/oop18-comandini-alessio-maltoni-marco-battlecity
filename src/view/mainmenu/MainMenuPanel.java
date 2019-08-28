package view.mainmenu;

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
 */
public class MainMenuPanel extends BorderPane {

    // Panel Magic Numbers.
    private static final double PANEL_PREF_WIDTH = MainWindowStage.STAGE_DIMESNION;
    private static final double PANEL_PREF_HEIGHT = MainWindowStage.STAGE_DIMESNION;
    // Top Magic Numbers.
    private static final double TOP_SPACING = MainWindowStage.STAGE_DIMESNION / 60.0;
    private static final double TOP_INSET_TOP = MainWindowStage.STAGE_DIMESNION / 20.0;
    private static final double TOP_INSET_RIGHT = 0.0;
    private static final double TOP_INSET_BOTTOM = MainWindowStage.STAGE_DIMESNION / 13.0;
    private static final double TOP_INSET_LEFT = MainWindowStage.STAGE_DIMESNION / 20.0;
    private static final double TOP_FONT_SIZE = MainWindowStage.STAGE_DIMESNION / 30.0;
    // Center Magic Numbers.
    private static final double CENTER_SPACING = MainWindowStage.STAGE_DIMESNION / 60.0;
    private static final double CENTER_INSET_TOP = MainWindowStage.STAGE_DIMESNION / 20.0;
    private static final double CENTER_INSET_RIGHT = 0.0;
    private static final double CENTER_INSET_BOTTOM = 0.0;
    private static final double CENTER_INSET_LEFT = MainWindowStage.STAGE_DIMESNION / 3.75;
    private static final double MAIN_IMAGE_WIDTH = MainWindowStage.STAGE_DIMESNION / 1.3;
    private static final double MAIN_IMAGE_HEIGHT = MainWindowStage.STAGE_DIMESNION / 4.0;
    private static final double MENU_ITEM_SPACING = 10.0;
    // Bottom Magic Numbers.
    private static final double BOTTOM_SPACING = MainWindowStage.STAGE_DIMESNION / 30.0;
    private static final double BOTTOM_INSET_TOP = MainWindowStage.STAGE_DIMESNION / 10.0;
    private static final double BOTTOM_INSET_RIGHT = 0.0;
    private static final double BOTTOM_INSET_BOTTOM = MainWindowStage.STAGE_DIMESNION / 20.0;
    private static final double BOTTOM_INSET_LEFT = 0.0;
    private static final double TEXT_COMPANY_FONT_SIZE = MainWindowStage.STAGE_DIMESNION / 24.0;
    private static final double TEXT_COPYRIGHT_FONT_SIZE = MainWindowStage.STAGE_DIMESNION / 30.0;
    private static final double TEXT_RIGHTS_FONT_SIZE = MainWindowStage.STAGE_DIMESNION / 30.0;

    // List of the menu items.
    private List<MainMenuItem> items;

    /**
     * Constructor for the main menu panel.
     */
    public MainMenuPanel() {
        init();
    }

    /**
     * Method that create the Main Menu from steps.
     */
    private void init() {
        items = new ArrayList<MainMenuItem>();
        setPrefSize(PANEL_PREF_WIDTH, PANEL_PREF_HEIGHT);
        createBackground();
        createTop();
        createCenter();
        createBottom();
    }

    /**
     * Method that creates the background of the Main Menu.
     */
    private void createBackground() {
        BackgroundFill backgroundFill = new BackgroundFill(Color.BLACK, CornerRadii.EMPTY, Insets.EMPTY);
        Background background = new Background(backgroundFill);
        setBackground(background);
    }

    /**
     * Method that creates the top of the Main Menu.
     */
    private void createTop() {
        // Set the layout.
        VBox vBox = new VBox(TOP_SPACING);
        vBox.setAlignment(Pos.CENTER_LEFT);
        vBox.setPadding(new Insets(TOP_INSET_TOP, TOP_INSET_RIGHT, TOP_INSET_BOTTOM, TOP_INSET_LEFT));

        // Set the text.
        Text score = new Text("I-     00 " + " HI- 20000");
        score.setFill(Color.WHITE);
        score.setFont(FontUtility.getInstance().getFont(Fonts.PRESS_START));
        score.setStyle("-fx-font-size: " + Double.toString(TOP_FONT_SIZE));

        vBox.getChildren().addAll(score);
        setTop(vBox);
    }

    /**
     * Method that creates the center of the Main Menu.
     */
    private void createCenter() {
        // Set the layout.
        VBox vBoxCenter = new VBox(CENTER_SPACING);
        vBoxCenter.setAlignment(Pos.CENTER);
        VBox vBoxMenuItem = new VBox(MENU_ITEM_SPACING);
        vBoxMenuItem.setAlignment(Pos.CENTER);
        vBoxMenuItem.setPadding(new Insets(CENTER_INSET_TOP, CENTER_INSET_RIGHT, CENTER_INSET_BOTTOM, CENTER_INSET_LEFT));

        // Set the main image.
        ImageView ivMainTitle = new ImageView(ImageUtility.getInstance().getImage(Sprite.MAIN_TITLE));
        ivMainTitle.setFitWidth(MAIN_IMAGE_WIDTH);
        ivMainTitle.setFitHeight(MAIN_IMAGE_HEIGHT);

        // Set the items of the menu.
        MainMenuItem mi1 = new MainMenuItem("1 PLAYER");
        MainMenuItem mi2 = new MainMenuItem("2 PLAYERS");
        MainMenuItem mi3 = new MainMenuItem("CONSTRUCTION");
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
        VBox vBox = new VBox(BOTTOM_SPACING);
        vBox.setAlignment(Pos.CENTER);
        vBox.setPadding(new Insets(BOTTOM_INSET_TOP, BOTTOM_INSET_RIGHT, BOTTOM_INSET_BOTTOM, BOTTOM_INSET_LEFT));

        // Set the company text.
        Text company = new Text("namcot");
        company.setFont(FontUtility.getInstance().getFont(Fonts.NAMCO));
        company.setFill(Color.RED);
        company.setStyle("-fx-font-weight: bold; -fx-font-size: " + Double.toString(TEXT_COMPANY_FONT_SIZE) + ";");

        // Set the copyright text.
        Text copyright = new Text("© 1980 1985 NAMCO LTD.");
        copyright.setFill(Color.WHITE);
        copyright.setFont(FontUtility.getInstance().getFont(Fonts.PRESS_START));
        copyright.setStyle("-fx-font-weight: bold; -fx-font-size: " + Double.toString(TEXT_COPYRIGHT_FONT_SIZE) + ";");

        // Set the rights text.
        Text rights = new Text("ALL RIGHTS RESERVED");
        rights.setFill(Color.WHITE);
        rights.setFont(FontUtility.getInstance().getFont(Fonts.PRESS_START));
        rights.setStyle("-fx-font-weight: bold; -fx-font-size: " + Double.toString(TEXT_RIGHTS_FONT_SIZE) + ";");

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
