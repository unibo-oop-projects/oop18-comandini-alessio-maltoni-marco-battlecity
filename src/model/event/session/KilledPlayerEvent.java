package model.event.session;

import model.entities.Tank;

public final class KilledPlayerEvent implements SessionEvent {

    private final Tank tank;

    public KilledPlayerEvent(Tank tank) {
        this.tank = tank;
    }
    public Tank getKilledTank() {
        return tank;
    }

}
