package model.world.event;

import model.Event;
import model.entities.Bullet;
import model.entities.Tank;

public final class TankDestroyEvent extends Event {

    private final Tank tank;
    private final Bullet bullet;

    public TankDestroyEvent(Tank tank, Bullet sourceBullet) {
        this.bullet = sourceBullet;
        this.tank = tank;
    }

    public Tank getTank() {
        return this.tank;
    }

    public Bullet getSourceBullet() {
        return bullet;

    }

}
