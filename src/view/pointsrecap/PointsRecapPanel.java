package view.pointsrecap;

import controller.file.FileController;
import controller.file.FileControllerImpl;
import enums.GameFont;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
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
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.util.Duration;
import view.JavaFXView;

/**
 * This class create a Panel that display the points for the Points Recapitulation Scene.
 * The class extends the JavaFX's class AnchorPane.
 */
public class PointsRecapPanel extends BorderPane {

    // Magic Numbers.
    private static final double PANEL_PREF_WIDTH = JavaFXView.STAGE_DIMESNION;
    private static final double PANEL_PREF_HEIGHT = JavaFXView.STAGE_DIMESNION;
    private static final double FONT_SIZE = JavaFXView.STAGE_DIMESNION / 28.0;
    private static final int DURATION_ANIMATIONS_MS = 300;
    private static final int DELTA_POINTS = 100;

    // Top Magic Numbers.
    private static final double TOP_WIDTH = JavaFXView.STAGE_DIMESNION;
    private static final double TOP_HEIGHT = JavaFXView.STAGE_DIMESNION / 6.0;
    private static final double SPACING_TOP = JavaFXView.STAGE_DIMESNION / 30.0;
    private static final double SPACING_HI_SCORE = JavaFXView.STAGE_DIMESNION / 25.0;

    // Others.
    private static final double RIGHT_WIDTH = JavaFXView.STAGE_DIMESNION / 3.0;
    private static final double RIGHT_HEIGHT = JavaFXView.STAGE_DIMESNION - TOP_HEIGHT;
    private static final double BOTTOM_WIDTH = JavaFXView.STAGE_DIMESNION;
    private static final double BOTTOM_HEIGHT = JavaFXView.STAGE_DIMESNION / 7.0;
    private static final double CENTER_WIDTH = JavaFXView.STAGE_DIMESNION / 3.0;
    private static final double CENTER_HEIGHT = JavaFXView.STAGE_DIMESNION - TOP_HEIGHT - BOTTOM_HEIGHT;

    // Left Magic Numbers.
    private static final double LEFT_WIDTH = JavaFXView.STAGE_DIMESNION / 3.0;
    private static final double LEFT_HEIGHT = JavaFXView.STAGE_DIMESNION - TOP_HEIGHT - BOTTOM_HEIGHT;
    private static final double SPACING_LEFT = JavaFXView.STAGE_DIMESNION / 20.0;
    private static final double LEFT_POINTS_SPACING = JavaFXView.STAGE_DIMESNION / 30.0;

    // Magic Numbers for tries.
    private static final int HI_SCORE = 20000;
    private static final int POINTS1_P1 = 1200;
    private static final int POINTS2_P1 = 500;
    private static final int POINTS3_P1 = 800;
    private static final int POINTS4_P1 = 0;
    private static final int TOTAL_POINTS_P1 = POINTS1_P1 + POINTS2_P1 + POINTS3_P1 + POINTS4_P1;


    // The file controller.
    private FileController fc;

    // Points.
    private Text points1P1;
    private Text points2P1;
    private Text points3P1;
    private Text points4P1;

    // Counters.
    private int counterPoints1P1 = 0;
    private int counterPoints2P1 = 0;
    private int counterPoints3P1 = 0;
    private int counterPoints4P1 = 0;

    // Animations.
    private Timeline animationPoints1P1;
    private Timeline animationPoints2P1;
    private Timeline animationPoints3P1;
    private Timeline animationPoints4P1;


    /**
     * Constructor method.
     */
    public PointsRecapPanel() {
        fc = new FileControllerImpl();
        points1P1 = createText("", Color.WHITE);
        points2P1 = createText("", Color.WHITE);
        points3P1 = createText("", Color.WHITE);
        points4P1 = createText("", Color.WHITE);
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
        createCenter();
        createAnimations();
        playAnimations();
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
        VBox topPane = new VBox(SPACING_TOP);
        topPane.setPrefWidth(TOP_WIDTH);
        topPane.setPrefHeight(TOP_HEIGHT);
        topPane.setAlignment(Pos.CENTER);
        topPane.setBorder(new Border(new BorderStroke(Color.WHITE, 
                BorderStrokeStyle.SOLID, CornerRadii.EMPTY, BorderWidths.DEFAULT)));

        Text hiScore = createText("HI-SCORE", Color.RED);
        Text scoreNumber = createText(Integer.toString(HI_SCORE), Color.ORANGE);
        HBox totalText = new HBox(SPACING_HI_SCORE);
        totalText.setAlignment(Pos.CENTER);
        totalText.getChildren().addAll(hiScore, scoreNumber);

        Text stage = createText("STAGE " + Integer.toString(1), Color.WHITE);

        topPane.getChildren().addAll(totalText, stage);
        setTop(topPane);
    }

    private void createRight() {
        VBox rightPane = new VBox();
        rightPane.setPrefWidth(RIGHT_WIDTH);
        rightPane.setPrefHeight(RIGHT_HEIGHT);
        rightPane.setAlignment(Pos.CENTER_RIGHT);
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
        VBox leftPane = new VBox(SPACING_LEFT);
        leftPane.setPrefWidth(LEFT_WIDTH);
        leftPane.setPrefHeight(LEFT_HEIGHT);
        leftPane.setAlignment(Pos.CENTER_RIGHT);
        leftPane.setBorder(new Border(new BorderStroke(Color.WHITE, 
                BorderStrokeStyle.SOLID, CornerRadii.EMPTY, BorderWidths.DEFAULT)));

        Text player = createText("I-PLAYER", Color.RED);
        Text score = createText(Integer.toString(TOTAL_POINTS_P1), Color.ORANGE);
        Text pts1 = createText("PTS", Color.WHITE);
        Text pts2 = createText("PTS", Color.WHITE);
        Text pts3 = createText("PTS", Color.WHITE);
        Text pts4 = createText("PTS", Color.WHITE);
        Text total = createText("TOTAL", Color.WHITE);

        HBox hbPoints1 = new HBox(LEFT_POINTS_SPACING);
        hbPoints1.setAlignment(Pos.CENTER_RIGHT);
        hbPoints1.getChildren().addAll(points1P1, pts1);
        HBox hbPoints2 = new HBox(LEFT_POINTS_SPACING);
        hbPoints2.setAlignment(Pos.CENTER_RIGHT);
        hbPoints2.getChildren().addAll(points2P1, pts2);
        HBox hbPoints3 = new HBox(LEFT_POINTS_SPACING);
        hbPoints3.setAlignment(Pos.CENTER_RIGHT);
        hbPoints3.getChildren().addAll(points3P1, pts3);
        HBox hbPoints4 = new HBox(LEFT_POINTS_SPACING);
        hbPoints4.setAlignment(Pos.CENTER_RIGHT);
        hbPoints4.getChildren().addAll(points4P1, pts4);

        leftPane.getChildren().addAll(player, score, hbPoints1, hbPoints2, hbPoints3, hbPoints4, total);
        setLeft(leftPane);
    }

    private void createCenter() {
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

    private Text createText(final String string, final Color color) {
        Text text = new Text(string);
        text.setFill(color);
        text.setFont(fc.getFont(GameFont.PRESS_START));
        text.setStyle("-fx-font-size: " + Double.toString(FONT_SIZE));
        return text;
    }

    private void createAnimations() {
        /* ANIMATION FOR THE FIRST POINTS ON THE LEFT */
        animationPoints1P1 = new Timeline();
        animationPoints1P1.setCycleCount(Timeline.INDEFINITE);
        animationPoints1P1.getKeyFrames().add(
                new KeyFrame(Duration.millis(DURATION_ANIMATIONS_MS),
                  new EventHandler<ActionEvent>() {
                    public void handle(final ActionEvent event) {
                        points1P1.setText(Integer.toString(counterPoints1P1));
                        counterPoints1P1 += DELTA_POINTS;
                        if (counterPoints1P1 >= (POINTS1_P1 + DELTA_POINTS)) {
                            animationPoints1P1.stop();
                            animationPoints2P1.play();
                        }
                      }
                }));
        /* ANIMATION FOR THE SECOND POINTS ON THE LEFT */
        animationPoints2P1 = new Timeline();
        animationPoints2P1.setCycleCount(Timeline.INDEFINITE);
        animationPoints2P1.getKeyFrames().add(
                new KeyFrame(Duration.millis(DURATION_ANIMATIONS_MS),
                  new EventHandler<ActionEvent>() {
                    public void handle(final ActionEvent event) {
                        points2P1.setText(Integer.toString(counterPoints2P1));
                        counterPoints2P1 += DELTA_POINTS;
                        if (counterPoints2P1 >= (POINTS2_P1 + DELTA_POINTS)) {
                            animationPoints2P1.stop();
                            animationPoints3P1.play();
                        }
                      }
                }));
        /* ANIMATION FOR THE THIRD POINTS ON THE LEFT */
        animationPoints3P1 = new Timeline();
        animationPoints3P1.setCycleCount(Timeline.INDEFINITE);
        animationPoints3P1.getKeyFrames().add(
                new KeyFrame(Duration.millis(DURATION_ANIMATIONS_MS),
                  new EventHandler<ActionEvent>() {
                    public void handle(final ActionEvent event) {
                        points3P1.setText(Integer.toString(counterPoints3P1));
                        counterPoints3P1 += DELTA_POINTS;
                        if (counterPoints3P1 >= (POINTS3_P1 + DELTA_POINTS)) {
                            animationPoints3P1.stop();
                            animationPoints4P1.play();
                        }
                      }
                }));
        /* ANIMATION FOR THE FOURTH POINTS ON THE LEFT */
        animationPoints4P1 = new Timeline();
        animationPoints4P1.setCycleCount(Timeline.INDEFINITE);
        animationPoints4P1.getKeyFrames().add(
                new KeyFrame(Duration.millis(DURATION_ANIMATIONS_MS),
                  new EventHandler<ActionEvent>() {
                    public void handle(final ActionEvent event) {
                        points4P1.setText(Integer.toString(counterPoints4P1));
                        counterPoints4P1 += DELTA_POINTS;
                        if (counterPoints4P1 >= (POINTS4_P1 + DELTA_POINTS)) {
                            animationPoints4P1.stop();
                        }
                      }
                }));
    }

    private void playAnimations() {
        animationPoints1P1.play();
    }

}
