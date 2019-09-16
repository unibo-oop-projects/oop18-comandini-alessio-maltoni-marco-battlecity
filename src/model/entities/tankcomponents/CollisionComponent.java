package model.entities.tankcomponents;

import java.util.List;

import model.Event;
import model.World;
import model.common.Movement;
import model.common.Position;
import model.entities.BlockImpl;
import model.entities.GameEntity;
import model.entities.Tank;

public final class CollisionComponent extends AbstractTankComponent implements TankComponent {

    private final Tank attachedTank;
    private final List<Event> eventNotificator;
    private final World world;

    public CollisionComponent(final Tank attachedTank, final World world, final List<Event> events) {
        super(1);
        this.attachedTank = attachedTank;
        this.eventNotificator = events;
        this.world = world;
    }

    @Override
    public void useComponent() {
        world.getWorldEntity().stream().filter(e -> e instanceof BlockImpl).forEach(block -> {
            if (this.collide(block)) {
                this.attachedTank.setMovement(Movement.empty());
            }
        });

    }

    private boolean collide(final GameEntity entity) {
        final Position pos = this.attachedTank.getActualPosition();
        final Movement mov = this.attachedTank.getActualMovement();
        double ax, ay;
        final double xFirstOffset = this.attachedTank.getDimension().getWidth();
        final double yFirstOffset = this.attachedTank.getDimension().getWidth();
        ax = pos.getX() + mov.getXMovement();
        ay = pos.getY() + mov.getYMovement();

        double ex, ey;
        ex = entity.getActualPosition().getX();
        ey = entity.getActualPosition().getY();

        return (ex > ax && ex < ax + xFirstOffset) && (ey > ay && ey < ay + yFirstOffset);

    }

}
