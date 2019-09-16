package model.world.event;

import model.Event;
import model.entities.Bullet;

public class BulletDestroyEvent extends Event {

    private final Bullet bullet;

    public BulletDestroyEvent(Bullet bullet) {
        this.bullet = bullet;
    }

    public final Bullet getBullet() {
        return bullet;
    }

}
