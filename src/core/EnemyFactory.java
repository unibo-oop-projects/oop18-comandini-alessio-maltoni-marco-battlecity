package core;

import enums.Sprite;
import model.Enemy;
import model.entities.Tank;
import model.entities.TankImpl;
import model.entities.tankcomponents.ArmorComponent;
import model.entities.tankcomponents.FastBulletComponent;
import model.entities.tankcomponents.SpeedComponent;

public final class EnemyFactory {

    private EnemyFactory() {

    }

    public static Tank getEnemy(Enemy enemyType) {
        final Tank tank = new TankImpl(Sprite.ENEMY_ICON);
        switch (enemyType) {
        case ARMORED:
            tank.attach(new ArmorComponent()).attach(new ArmorComponent()).attach(new ArmorComponent());
            tank.setSprite(Sprite.ENEMY_ICON);
            break;

        case FAST:
            tank.attach(new SpeedComponent(tank));
            tank.setSprite(Sprite.ENEMY_ICON);
            break;

        case POWER:
            tank.attach(new FastBulletComponent());
            tank.setSprite(Sprite.ENEMY_ICON);
            break;

        default:
            break;
        }

        return tank;
    }

}
