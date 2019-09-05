package enums;

/**
 * Enumeration for each stage blocks.
 */
public enum StageMap {

    /**
     * Blocks for the level 1.
     */
    BLOCKS_LEVEL_01("blocks_level_01.txt"),
    /**
     * Blocks for the level 2.
     */
    BLOCKS_LEVEL_02("blocks_level_02.txt"),
    /**
     * Blocks for the level 3.
     */
    BLOCKS_LEVEL_03("blocks_level_03.txt"),
    /**
     * Blocks for the level 4.
     */
    BLOCKS_LEVEL_04("blocks_level_04.txt"),
    /**
     * Blocks for the level 5.
     */
    BLOCKS_LEVEL_05("blocks_level_05.txt"),
    /**
     * Blocks for the level 6.
     */
    BLOCKS_LEVEL_06("blocks_level_06.txt"),
    /**
     * Blocks for the level 7.
     */
    BLOCKS_LEVEL_07("blocks_level_07.txt"),
    /**
     * Blocks for the level 8.
     */
    BLOCKS_LEVEL_08("blocks_level_08.txt"),
    /**
     * Blocks for the level 9.
     */
    BLOCKS_LEVEL_09("blocks_level_09.txt"),
    /**
     * Blocks for the level 10.
     */
    BLOCKS_LEVEL_10("blocks_level_10.txt"),
    /**
     * Blocks for the level 11.
     */
    BLOCKS_LEVEL_11("blocks_level_11.txt"),
    /**
     * Blocks for the level 12.
     */
    BLOCKS_LEVEL_12("blocks_level_12.txt"),
    /**
     * Blocks for the level 13.
     */
    BLOCKS_LEVEL_13("blocks_level_13.txt"),
    /**
     * Blocks for the level 14.
     */
    BLOCKS_LEVEL_14("blocks_level_14.txt"),
    /**
     * Blocks for the level 15.
     */
    BLOCKS_LEVEL_15("blocks_level_15.txt"),
    /**
     * Blocks for the level 16.
     */
    BLOCKS_LEVEL_16("blocks_level_16.txt"),
    /**
     * Blocks for the level 17.
     */
    BLOCKS_LEVEL_17("blocks_level_17.txt"),
    /**
     * Blocks for the level 18.
     */
    BLOCKS_LEVEL_18("blocks_level_18.txt"),
    /**
     * Blocks for the level 19.
     */
    BLOCKS_LEVEL_19("blocks_level_19.txt"),
    /**
     * Blocks for the level 20.
     */
    BLOCKS_LEVEL_20("blocks_level_20.txt"),
    /**
     * Blocks for the level 21.
     */
    BLOCKS_LEVEL_21("blocks_level_21.txt"),
    /**
     * Blocks for the level 22.
     */
    BLOCKS_LEVEL_22("blocks_level_22.txt"),
    /**
     * Blocks for the level 23.
     */
    BLOCKS_LEVEL_23("blocks_level_23.txt"),
    /**
     * Blocks for the level 24.
     */
    BLOCKS_LEVEL_24("blocks_level_24.txt"),
    /**
     * Blocks for the level 25.
     */
    BLOCKS_LEVEL_25("blocks_level_25.txt"),
    /**
     * Blocks for the level 26.
     */
    BLOCKS_LEVEL_26("blocks_level_26.txt"),
    /**
     * Blocks for the level 27.
     */
    BLOCKS_LEVEL_27("blocks_level_27.txt"),
    /**
     * Blocks for the level 28.
     */
    BLOCKS_LEVEL_28("blocks_level_28.txt"),
    /**
     * Blocks for the level 29.
     */
    BLOCKS_LEVEL_29("blocks_level_29.txt"),
    /**
     * Blocks for the level 30.
     */
    BLOCKS_LEVEL_30("blocks_level_30.txt"),
    /**
     * Blocks for the level 31.
     */
    BLOCKS_LEVEL_31("blocks_level_31.txt"),
    /**
     * Blocks for the level 32.
     */
    BLOCKS_LEVEL_32("blocks_level_32.txt"),
    /**
     * Blocks for the level 33.
     */
    BLOCKS_LEVEL_33("blocks_level_33.txt"),
    /**
     * Blocks for the level 34.
     */
    BLOCKS_LEVEL_34("blocks_level_34.txt"),
    /**
     * Blocks for the level 35.
     */
    BLOCKS_LEVEL_35("blocks_level_35.txt");

    // The name which the file is stored on the disk with extension.
    private String fileName;
    // The path of the image on disk.
    private String path;
    // The directory which the image is stored.
    private static final String DIR = "blocks_lists";

    /**
     * Constructor of the enumeration.
     * 
     * @param fileName the name which the file is stored on the disk with
     *                  extension.
     */
    StageMap(final String fileName) {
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
