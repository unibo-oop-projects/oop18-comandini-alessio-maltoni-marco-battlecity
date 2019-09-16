package model.event.world;

import model.entities.Bullet;

public class BulletDestroyEvent extends WorldEvent {

    private final Bullet bullet;

    public BulletDestroyEvent(Bullet bullet) {
        this.bullet = bullet;
    }

    public final Bullet getBullet() {
        return bullet;
    }

}
