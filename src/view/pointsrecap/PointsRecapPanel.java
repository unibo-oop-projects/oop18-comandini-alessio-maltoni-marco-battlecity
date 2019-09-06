package view.pointsrecap;

import controller.file.FileController;
import controller.file.FileControllerImpl;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.Border;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.BorderStroke;
import javafx.scene.layout.BorderStrokeStyle;
import javafx.scene.layout.BorderWidths;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import view.JavaFXView;

/**
 * This class create a Panel that display the points for the Points Recap Scene.
 * The class extends the JavaFX's class AnchorPane.
 */
public class PointsRecapPanel extends BorderPane {

    // Magic Numbers.
    private static final double PANEL_PREF_WIDTH = JavaFXView.STAGE_DIMESNION;
    private static final double PANEL_PREF_HEIGHT = JavaFXView.STAGE_DIMESNION;

    // Border dimensions
    private static final double TOP_WIDTH = JavaFXView.STAGE_DIMESNION;
    private static final double TOP_HEIGHT = JavaFXView.STAGE_DIMESNION / 8.0;
    private static final double RIGHT_WIDTH = JavaFXView.STAGE_DIMESNION / 3.0;
    private static final double RIGHT_HEIGHT = JavaFXView.STAGE_DIMESNION - TOP_HEIGHT;
    private static final double BOTTOM_WIDTH = JavaFXView.STAGE_DIMESNION;
    private static final double BOTTOM_HEIGHT = JavaFXView.STAGE_DIMESNION / 7.0;
    private static final double LEFT_WIDTH = JavaFXView.STAGE_DIMESNION / 3.0;
    private static final double LEFT_HEIGHT = JavaFXView.STAGE_DIMESNION - TOP_HEIGHT - BOTTOM_HEIGHT;
    private static final double CENTER_WIDTH = JavaFXView.STAGE_DIMESNION / 3.0;
    private static final double CENTER_HEIGHT = JavaFXView.STAGE_DIMESNION - TOP_HEIGHT - BOTTOM_HEIGHT;


    // The file controller.
    private FileController fc;

    /**
     * Constructor method.
     */
    public PointsRecapPanel() {
        fc = new FileControllerImpl();
        init();
    }

    /**
     * Method that initialize the panel.
     */
    private void init() {
        setPrefSize(PANEL_PREF_WIDTH, PANEL_PREF_HEIGHT);
        createBackground();
        createTop();
        createRight();
        createBottom();
        createLeft();
        setCenter();
    }

    /**
     * Method that set the background of the Scene.
     */
    private void createBackground() {
        BackgroundFill backgroundFill = new BackgroundFill(Color.BLACK, CornerRadii.EMPTY, Insets.EMPTY);
        Background background = new Background(backgroundFill);
        setBackground(background);
    }

    private void createTop() {
        VBox topPane = new VBox();
        topPane.setPrefWidth(TOP_WIDTH);
        topPane.setPrefHeight(TOP_HEIGHT);
        topPane.setAlignment(Pos.CENTER);
        topPane.setBorder(new Border(new BorderStroke(Color.WHITE, 
                BorderStrokeStyle.SOLID, CornerRadii.EMPTY, BorderWidths.DEFAULT)));
        Label label = new Label("Ciao");
        topPane.getChildren().add(label);
        setTop(topPane);
    }

    private void createRight() {
        VBox rightPane = new VBox();
        rightPane.setPrefWidth(RIGHT_WIDTH);
        rightPane.setPrefHeight(RIGHT_HEIGHT);
        rightPane.setAlignment(Pos.CENTER_LEFT);
        rightPane.setBorder(new Border(new BorderStroke(Color.WHITE, 
                BorderStrokeStyle.SOLID, CornerRadii.EMPTY, BorderWidths.DEFAULT)));
        Label label = new Label("Ciao");
        rightPane.getChildren().add(label);
        setRight(rightPane);
    }

    private void createBottom() {
        VBox bottomPane = new VBox();
        bottomPane.setPrefWidth(BOTTOM_WIDTH);
        bottomPane.setPrefHeight(BOTTOM_HEIGHT);
        bottomPane.setAlignment(Pos.CENTER);
        bottomPane.setBorder(new Border(new BorderStroke(Color.WHITE, 
                BorderStrokeStyle.SOLID, CornerRadii.EMPTY, BorderWidths.DEFAULT)));
        Label label = new Label("Ciao");
        bottomPane.getChildren().add(label);
        setBottom(bottomPane);
    }

    private void createLeft() {
        VBox leftPane = new VBox();
        leftPane.setPrefWidth(LEFT_WIDTH);
        leftPane.setPrefHeight(LEFT_HEIGHT);
        leftPane.setAlignment(Pos.CENTER_RIGHT);
        leftPane.setBorder(new Border(new BorderStroke(Color.WHITE, 
                BorderStrokeStyle.SOLID, CornerRadii.EMPTY, BorderWidths.DEFAULT)));
        Label label = new Label("Ciao");
        leftPane.getChildren().add(label);
        setLeft(leftPane);
    }

    private void setCenter() {
        VBox centerPane = new VBox();
        centerPane.setPrefWidth(CENTER_WIDTH);
        centerPane.setPrefHeight(CENTER_HEIGHT);
        centerPane.setAlignment(Pos.CENTER);
        centerPane.setBorder(new Border(new BorderStroke(Color.WHITE, 
                BorderStrokeStyle.SOLID, CornerRadii.EMPTY, BorderWidths.DEFAULT)));
        Label label = new Label("Ciao");
        centerPane.getChildren().add(label);
        setCenter(centerPane);
    }

}
