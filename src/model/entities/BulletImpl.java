package model.entities;

import enums.Sprite;
import model.command.Direction;
import model.common.Dimension;
import model.common.DimensionImpl;
import model.common.Movement;
import model.common.MovementImpl;
import model.common.Position;

public class BulletImpl extends AbstractGameEntity implements Bullet {

    private static final Dimension DEFAULT_BULLET_DIMENSION = new DimensionImpl(0.4, 0.4);
    private final Power power;
    private final Movement fixedMovement;

    public BulletImpl(final Position position, final Movement movement, final Power power) {
        super(Sprite.BULLET, position, movement, DEFAULT_BULLET_DIMENSION);
        this.fixedMovement = new MovementImpl(movement.getXMovement(), movement.getYMovement());
        this.power = power;
    }

    @Override
    public void updateState() {
        super.setPosition(getActualPosition().getSumPosition(fixedMovement.getXMovement(),fixedMovement.getYMovement()));
    }

    @Override
    public Power getPower() {
        return this.power;
    }

}
