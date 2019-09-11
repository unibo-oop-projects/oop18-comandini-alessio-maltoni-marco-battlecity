package model.entities;

import model.common.Movement;
import model.common.MovementImpl;
import model.common.Position;
import enums.Sprite;

public abstract class AbstractGameEntity implements GameEntity {
    private Position position;
    private Movement movement;
    private Sprite sprite;

    public AbstractGameEntity(final Sprite sprite, final Position position, final Movement movement) {
        this.sprite = sprite;
        this.position = position;
        this.movement = movement;
    }

    @Override
    public void updateState() {
        this.position.update(movement);
        this.movement = new MovementImpl();
    }

    @Override
    public Position getActualPosition() {
        return this.position;
    }

    @Override
    public Movement getActualMovement() {
        return this.movement;
    }

    @Override
    public void setMovement(final Movement newMovement) {
        this.movement = newMovement;
    }

    @Override
    public void setPosition(final Position newPosition) {
        this.position = newPosition;
    }

    @Override
    public Sprite getSprite() {
        return this.sprite;
    }

    @Override
    public void setSprite(final Sprite sprite) {
        this.sprite = sprite;
    }
}
