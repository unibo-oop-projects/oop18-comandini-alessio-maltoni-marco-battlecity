package enums;

/**
 * This Enumeration identifies a scene image stored on the disk and its path.
 */
public enum SceneImage {

    /**
     * The image of a white arrow with up direction.
     */
    ARROW("arrow.png"),
    /**
     * The image of the enemy icon to be defeated.
     */
    ENEMY_ICON("enemy_icon.png"),
    /**
     * The image of the flag that indicates the current stage.
     */
    FLAG_STAGE("flag_stage.png"),
    /**
     * The image of the text: "GAME OVER".
     */
    GAME_OVER("game_over.png"),
    /**
     * The image the lives left.
     */
    LIVES_ICON("lives_icon.png"),
    /**
     * The image of the Main Title: "BATTLE CITY".
     */
    MAIN_TITLE("main_title.png"),
    /**
     * The image of the main player tank. It is yellow and UP-directed.
     */
    PLAYER_ICON("player_icon.png");

    // The name which the image is stored on the disk with extension.
    private String sceneImageName;
    // The path of the image on disk.
    private String path;
    // The first directory which the image is stored.
    private static final String DIR1 = "res";
    // The second directory which the image is stored.
    private static final String DIR2 = "scene_images";
    // The file separator according the OS.
    private final String fileSeparator = System.getProperty("file.separator");

    /**
     * Constructor of the enumeration.
     * 
     * @param sceneImageName the name which the image is stored on the disk with
     *                  extension.
     */
    SceneImage(final String sceneImageName) {
        this.sceneImageName = sceneImageName;
        path = DIR1 + fileSeparator + DIR2 + fileSeparator + this.sceneImageName;
    }

    /**
     * Getter method of the path of the Image.
     * 
     * @return the path of the image on disk.
     */
    public String getPath() {
        return path;
    }
}
