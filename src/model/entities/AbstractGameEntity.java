package model.entities;

import model.Movement;
import model.Position;
import enums.Sprite;

public abstract class AbstractGameEntity implements GameEntity {
    final private Position position;
    private Movement movement;
    final private Sprite sprite;

    public AbstractGameEntity(final Sprite sprite, final Position position, final Movement movement) {
        this.sprite = sprite;
        this.position = position;
        this.movement = movement;
    }

    @Override
    public void updateState() {
        this.position.update(movement);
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
    public Sprite getSprite() {
        return this.sprite;
    }

}
