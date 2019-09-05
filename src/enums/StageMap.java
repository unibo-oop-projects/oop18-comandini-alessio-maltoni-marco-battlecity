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
     * Blocks for the level 1.
     */
    BLOCKS_LEVEL_02("blocks_level_02.txt"),
    /**
     * Blocks for the level 1.
     */
    BLOCKS_LEVEL_03("blocks_level_03.txt"),
    /**
     * Blocks for the level 1.
     */
    BLOCKS_LEVEL_04("blocks_level_04.txt"),
    /**
     * Blocks for the level 1.
     */
    BLOCKS_LEVEL_05("blocks_level_05.txt");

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
