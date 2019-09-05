package core;

import java.util.LinkedList;
import java.util.Queue;

import controller.file.FileController;
import controller.file.FileControllerImpl;
import enums.Stage;
import enums.StageEnemies;
import enums.StageMap;

/**
 * A factory that creates the game levels.
 */
public final class LevelFactory {

    /*
     * Private constructor.
     */
    private LevelFactory() {
    }

    /**
     * Method that create a level and return it in order to the given stage.
     * @param stage the stage referred to the level.
     * @return the chosen level.
     */
    public static Level getLevel(final Stage stage) {
        final FileController fc = new FileControllerImpl();
        Level level = null;

        switch (stage) {
        case LEVEL_01:
            level = new LevelImpl(Stage.LEVEL_01,
                    fc.getStageMap(StageMap.BLOCKS_LEVEL_01),
                    fc.getStageEnemies(StageEnemies.ENEMIES_LEVEL_01));
            break;
        case LEVEL_02:
            level = new LevelImpl(Stage.LEVEL_02,
                    fc.getStageMap(StageMap.BLOCKS_LEVEL_02),
                    fc.getStageEnemies(StageEnemies.ENEMIES_LEVEL_02));
            break;
        case LEVEL_03:
            level = new LevelImpl(Stage.LEVEL_03,
                    fc.getStageMap(StageMap.BLOCKS_LEVEL_03),
                    fc.getStageEnemies(StageEnemies.ENEMIES_LEVEL_03));
            break;
        case LEVEL_04:
            level = new LevelImpl(Stage.LEVEL_04,
                    fc.getStageMap(StageMap.BLOCKS_LEVEL_04),
                    fc.getStageEnemies(StageEnemies.ENEMIES_LEVEL_04));
            break;
        case LEVEL_05:
            level = new LevelImpl(Stage.LEVEL_05,
                    fc.getStageMap(StageMap.BLOCKS_LEVEL_05),
                    fc.getStageEnemies(StageEnemies.ENEMIES_LEVEL_05));
            break;
        case LEVEL_06:
            level = new LevelImpl(Stage.LEVEL_06,
                    fc.getStageMap(StageMap.BLOCKS_LEVEL_06),
                    fc.getStageEnemies(StageEnemies.ENEMIES_LEVEL_06));
            break;
        case LEVEL_07:
            level = new LevelImpl(Stage.LEVEL_07,
                    fc.getStageMap(StageMap.BLOCKS_LEVEL_07),
                    fc.getStageEnemies(StageEnemies.ENEMIES_LEVEL_07));
            break;
        case LEVEL_08:
            level = new LevelImpl(Stage.LEVEL_08,
                    fc.getStageMap(StageMap.BLOCKS_LEVEL_08),
                    fc.getStageEnemies(StageEnemies.ENEMIES_LEVEL_08));
            break;
        case LEVEL_09:
            level = new LevelImpl(Stage.LEVEL_09,
                    fc.getStageMap(StageMap.BLOCKS_LEVEL_09),
                    fc.getStageEnemies(StageEnemies.ENEMIES_LEVEL_09));
            break;
        case LEVEL_10:
            level = new LevelImpl(Stage.LEVEL_10,
                    fc.getStageMap(StageMap.BLOCKS_LEVEL_10),
                    fc.getStageEnemies(StageEnemies.ENEMIES_LEVEL_10));
            break;
        case LEVEL_11:
            level = new LevelImpl(Stage.LEVEL_11,
                    fc.getStageMap(StageMap.BLOCKS_LEVEL_11),
                    fc.getStageEnemies(StageEnemies.ENEMIES_LEVEL_11));
            break;
        case LEVEL_12:
            level = new LevelImpl(Stage.LEVEL_12,
                    fc.getStageMap(StageMap.BLOCKS_LEVEL_12),
                    fc.getStageEnemies(StageEnemies.ENEMIES_LEVEL_12));
            break;
        case LEVEL_13:
            level = new LevelImpl(Stage.LEVEL_13,
                    fc.getStageMap(StageMap.BLOCKS_LEVEL_13),
                    fc.getStageEnemies(StageEnemies.ENEMIES_LEVEL_13));
            break;
        case LEVEL_14:
            level = new LevelImpl(Stage.LEVEL_14,
                    fc.getStageMap(StageMap.BLOCKS_LEVEL_14),
                    fc.getStageEnemies(StageEnemies.ENEMIES_LEVEL_14));
            break;
        case LEVEL_15:
            level = new LevelImpl(Stage.LEVEL_15,
                    fc.getStageMap(StageMap.BLOCKS_LEVEL_15),
                    fc.getStageEnemies(StageEnemies.ENEMIES_LEVEL_15));
            break;
        case LEVEL_16:
            level = new LevelImpl(Stage.LEVEL_16,
                    fc.getStageMap(StageMap.BLOCKS_LEVEL_16),
                    fc.getStageEnemies(StageEnemies.ENEMIES_LEVEL_16));
            break;
        case LEVEL_17:
            level = new LevelImpl(Stage.LEVEL_17,
                    fc.getStageMap(StageMap.BLOCKS_LEVEL_17),
                    fc.getStageEnemies(StageEnemies.ENEMIES_LEVEL_17));
            break;
        case LEVEL_18:
            level = new LevelImpl(Stage.LEVEL_18,
                    fc.getStageMap(StageMap.BLOCKS_LEVEL_18),
                    fc.getStageEnemies(StageEnemies.ENEMIES_LEVEL_18));
            break;
        case LEVEL_19:
            level = new LevelImpl(Stage.LEVEL_19,
                    fc.getStageMap(StageMap.BLOCKS_LEVEL_19),
                    fc.getStageEnemies(StageEnemies.ENEMIES_LEVEL_19));
            break;
        case LEVEL_20:
            level = new LevelImpl(Stage.LEVEL_20,
                    fc.getStageMap(StageMap.BLOCKS_LEVEL_20),
                    fc.getStageEnemies(StageEnemies.ENEMIES_LEVEL_20));
            break;
        case LEVEL_21:
            level = new LevelImpl(Stage.LEVEL_21,
                    fc.getStageMap(StageMap.BLOCKS_LEVEL_21),
                    fc.getStageEnemies(StageEnemies.ENEMIES_LEVEL_21));
            break;
        case LEVEL_22:
            level = new LevelImpl(Stage.LEVEL_22,
                    fc.getStageMap(StageMap.BLOCKS_LEVEL_22),
                    fc.getStageEnemies(StageEnemies.ENEMIES_LEVEL_22));
            break;
        case LEVEL_23:
            level = new LevelImpl(Stage.LEVEL_23,
                    fc.getStageMap(StageMap.BLOCKS_LEVEL_23),
                    fc.getStageEnemies(StageEnemies.ENEMIES_LEVEL_23));
            break;
        case LEVEL_24:
            level = new LevelImpl(Stage.LEVEL_24,
                    fc.getStageMap(StageMap.BLOCKS_LEVEL_24),
                    fc.getStageEnemies(StageEnemies.ENEMIES_LEVEL_24));
            break;
        case LEVEL_25:
            level = new LevelImpl(Stage.LEVEL_25,
                    fc.getStageMap(StageMap.BLOCKS_LEVEL_25),
                    fc.getStageEnemies(StageEnemies.ENEMIES_LEVEL_25));
            break;
        case LEVEL_26:
            level = new LevelImpl(Stage.LEVEL_26,
                    fc.getStageMap(StageMap.BLOCKS_LEVEL_26),
                    fc.getStageEnemies(StageEnemies.ENEMIES_LEVEL_26));
            break;
        case LEVEL_27:
            level = new LevelImpl(Stage.LEVEL_27,
                    fc.getStageMap(StageMap.BLOCKS_LEVEL_27),
                    fc.getStageEnemies(StageEnemies.ENEMIES_LEVEL_27));
            break;
        case LEVEL_28:
            level = new LevelImpl(Stage.LEVEL_28,
                    fc.getStageMap(StageMap.BLOCKS_LEVEL_28),
                    fc.getStageEnemies(StageEnemies.ENEMIES_LEVEL_28));
            break;
        case LEVEL_29:
            level = new LevelImpl(Stage.LEVEL_29,
                    fc.getStageMap(StageMap.BLOCKS_LEVEL_29),
                    fc.getStageEnemies(StageEnemies.ENEMIES_LEVEL_29));
            break;
        case LEVEL_30:
            level = new LevelImpl(Stage.LEVEL_30,
                    fc.getStageMap(StageMap.BLOCKS_LEVEL_30),
                    fc.getStageEnemies(StageEnemies.ENEMIES_LEVEL_30));
            break;
        case LEVEL_31:
            level = new LevelImpl(Stage.LEVEL_31,
                    fc.getStageMap(StageMap.BLOCKS_LEVEL_31),
                    fc.getStageEnemies(StageEnemies.ENEMIES_LEVEL_31));
            break;
        case LEVEL_32:
            level = new LevelImpl(Stage.LEVEL_32,
                    fc.getStageMap(StageMap.BLOCKS_LEVEL_32),
                    fc.getStageEnemies(StageEnemies.ENEMIES_LEVEL_32));
            break;
        case LEVEL_33:
            level = new LevelImpl(Stage.LEVEL_33,
                    fc.getStageMap(StageMap.BLOCKS_LEVEL_33),
                    fc.getStageEnemies(StageEnemies.ENEMIES_LEVEL_33));
            break;
        case LEVEL_34:
            level = new LevelImpl(Stage.LEVEL_34,
                    fc.getStageMap(StageMap.BLOCKS_LEVEL_34),
                    fc.getStageEnemies(StageEnemies.ENEMIES_LEVEL_34));
            break;
        case LEVEL_35:
            level = new LevelImpl(Stage.LEVEL_35,
                    fc.getStageMap(StageMap.BLOCKS_LEVEL_35),
                    fc.getStageEnemies(StageEnemies.ENEMIES_LEVEL_35));
            break;
        default:
            break;
        }

        return level;
    }

    /**
     * Method that return all the 35 levels in a queue.
     * @return all the 35 levels in a queue.
     */
    public static Queue<Level> getAllLevels() {
        Queue<Level> levels = new LinkedList<Level>();
        for (Stage stage : Stage.values()) {
            levels.add(LevelFactory.getLevel(stage));
        }
        return levels;
    }

}
