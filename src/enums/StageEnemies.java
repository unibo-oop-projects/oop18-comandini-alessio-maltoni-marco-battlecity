package enums;

/**
 * Enumeration for each stage enemies.
 */
public enum StageEnemies {

    /**
     * Enemies for the level 1.
     */
    ENEMIES_LEVEL_01("enemies_level_01.txt"),
    /**
     * Enemies for the level 2.
     */
    ENEMIES_LEVEL_02("enemies_level_02.txt"),
    /**
     * Enemies for the level 3.
     */
    ENEMIES_LEVEL_03("enemies_level_03.txt"),
    /**
     * Enemies for the level 4.
     */
    ENEMIES_LEVEL_04("enemies_level_04.txt"),
    /**
     * Enemies for the level 5.
     */
    ENEMIES_LEVEL_05("enemies_level_05.txt");
//    /**
//     * Enemies for the level 6.
//     */
//    ENEMIES_LEVEL_06("enemies_level_06.txt"),
//    /**
//     * Enemies for the level 7.
//     */
//    ENEMIES_LEVEL_07("enemies_level_07.txt"),
//    /**
//     * Enemies for the level 8.
//     */
//    ENEMIES_LEVEL_08("enemies_level_08.txt"),
//    /**
//     * Enemies for the level 9.
//     */
//    ENEMIES_LEVEL_09("enemies_level_09.txt"),
//    /**
//     * Enemies for the level 10.
//     */
//    ENEMIES_LEVEL_10("enemies_level_10.txt"),
//    /**
//     * Enemies for the level 11.
//     */
//    ENEMIES_LEVEL_11("enemies_level_11.txt"),
//    /**
//     * Enemies for the level 12.
//     */
//    ENEMIES_LEVEL_12("enemies_level_12.txt"),
//    /**
//     * Enemies for the level 13.
//     */
//    ENEMIES_LEVEL_13("enemies_level_13.txt"),
//    /**
//     * Enemies for the level 14.
//     */
//    ENEMIES_LEVEL_14("enemies_level_14.txt"),
//    /**
//     * Enemies for the level 15.
//     */
//    ENEMIES_LEVEL_15("enemies_level_15.txt"),
//    /**
//     * Enemies for the level 16.
//     */
//    ENEMIES_LEVEL_16("enemies_level_16.txt"),
//    /**
//     * Enemies for the level 17.
//     */
//    ENEMIES_LEVEL_17("enemies_level_17.txt"),
//    /**
//     * Enemies for the level 18.
//     */
//    ENEMIES_LEVEL_18("enemies_level_18.txt"),
//    /**
//     * Enemies for the level 19.
//     */
//    ENEMIES_LEVEL_19("enemies_level_19.txt"),
//    /**
//     * Enemies for the level 20.
//     */
//    ENEMIES_LEVEL_20("enemies_level_20.txt"),
//    /**
//     * Enemies for the level 21.
//     */
//    ENEMIES_LEVEL_21("enemies_level_21.txt"),
//    /**
//     * Enemies for the level 22.
//     */
//    ENEMIES_LEVEL_22("enemies_level_22.txt"),
//    /**
//     * Enemies for the level 23.
//     */
//    ENEMIES_LEVEL_23("enemies_level_23.txt"),
//    /**
//     * Enemies for the level 24.
//     */
//    ENEMIES_LEVEL_24("enemies_level_24.txt"),
//    /**
//     * Enemies for the level 25.
//     */
//    ENEMIES_LEVEL_25("enemies_level_25.txt"),
//    /**
//     * Enemies for the level 26.
//     */
//    ENEMIES_LEVEL_26("enemies_level_26.txt"),
//    /**
//     * Enemies for the level 27.
//     */
//    ENEMIES_LEVEL_27("enemies_level_27.txt"),
//    /**
//     * Enemies for the level 28.
//     */
//    ENEMIES_LEVEL_28("enemies_level_28.txt"),
//    /**
//     * Enemies for the level 29.
//     */
//    ENEMIES_LEVEL_29("enemies_level_29.txt"),
//    /**
//     * Enemies for the level 30.
//     */
//    ENEMIES_LEVEL_30("enemies_level_30.txt"),
//    /**
//     * Enemies for the level 31.
//     */
//    ENEMIES_LEVEL_31("enemies_level_31.txt"),
//    /**
//     * Enemies for the level 32.
//     */
//    ENEMIES_LEVEL_32("enemies_level_32.txt"),
//    /**
//     * Enemies for the level 33.
//     */
//    ENEMIES_LEVEL_33("enemies_level_33.txt"),
//    /**
//     * Enemies for the level 34.
//     */
//    ENEMIES_LEVEL_34("enemies_level_34.txt"),
//    /**
//     * Enemies for the level 35.
//     */
//    ENEMIES_LEVEL_35("enemies_level_35.txt");

    // The name which the file is stored on the disk with extension.
    private String fileName;
    // The path of the image on disk.
    private String path;
    // The directory which the image is stored.
    private static final String DIR = "enemies_lists";

    /**
     * Constructor of the enumeration.
     * 
     * @param fileName the name which the file is stored on the disk with
     *                  extension.
     */
    StageEnemies(final String fileName) {
        this.fileName = fileName;
        path = "/" + DIR + "/" + this.fileName;
    }

    /**
     * Getter method of the path of the File.
     * 
     * @return the path of the file on disk.
     */
    public String getPath() {
        return path;
    }
}
