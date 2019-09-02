package core;

import java.util.Iterator;
import java.util.stream.Stream;

import enums.Sprite;
import model.Enemy;
import model.Position;
import model.PositionImpl;
import model.entities.Tank;
import model.entities.TankImpl;
import model.entities.tankcomponents.ArmorComponent;
import model.entities.tankcomponents.FastBulletComponent;
import model.entities.tankcomponents.SpeedComponent;

public final class EnemyFactory {

    private static final Position FIRST_SPAWN = new PositionImpl();
    private final static Position SECOND_SPAWN = new PositionImpl();
    private final static Position THIRD_SPAWN = new PositionImpl();

    private static final Iterator<Position> SPAWN_ITERATOR = Stream.of(FIRST_SPAWN, SECOND_SPAWN, THIRD_SPAWN)
            .iterator();

    private EnemyFactory() {
    }

    /**
     * A method that from a given enemy type return a tank with the enemy
     * characteristics.
     * 
     * @param enemyType the type of the enemy to create
     * @return the tank create with the enemy characteristics attacched with an an
     *         AI
     */
    public static Tank getEnemy(final Enemy enemyType) {
        final Tank tank = new TankImpl(Sprite.ENEMY_ICON);
        switch (enemyType) {
        case ARMORED:
            initializeArmored(tank);
            break;

        case FAST:
            initializeFast(tank);
            break;

        case POWER:
            initializePower(tank);

            break;

        default:
            break;
        }
        attachNewAI(tank);
        assignPosition(tank);
        return tank;
    }

    private static void assignPosition(final Tank tank) {
        tank.setPosition(new PositionImpl(SPAWN_ITERATOR.next()));

    }

    private static void attachNewAI(final Tank tank) {
        // TODO Add this method when AI engine is ready

    }

    private static void initializePower(final Tank tank) {
        tank.attach(new FastBulletComponent());
        tank.setSprite(Sprite.ENEMY_POWER_TANK);

    }

    private static void initializeFast(final Tank tank) {
        tank.attach(new SpeedComponent(tank));
        tank.setSprite(Sprite.ENEMY_FAST_TANK);
    }

    private static void initializeArmored(final Tank tank) {
        tank.attach(new ArmorComponent()).attach(new ArmorComponent()).attach(new ArmorComponent());
        tank.setSprite(Sprite.ENEMY_ARMOR_TANK);
    }

}
