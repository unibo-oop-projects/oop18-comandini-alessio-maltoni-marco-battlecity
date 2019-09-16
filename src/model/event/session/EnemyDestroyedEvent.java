package model.event.session;

import java.util.Optional;

import model.enemy.Enemy;
import model.entities.Tank;

public class EnemyDestroyedEvent implements SessionEvent {

    private final Tank killerTank;
    private final Optional<Enemy> destroyedType;

    public EnemyDestroyedEvent(final Tank killerTank, final Optional<Enemy> destroyedType) {
        this.killerTank = killerTank;
        this.destroyedType = destroyedType;
    }

    public Optional<Enemy> getDestroyedType() {
        return destroyedType;
    }

    public Tank getKillerTank() {
        return killerTank;
    }

}
