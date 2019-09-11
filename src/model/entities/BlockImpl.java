package model.entities;

import enums.Sprite;
import model.common.Movement;
import model.common.MovementImpl;
import model.common.Position;

public class BlockImpl extends AbstractGameEntity implements Block {

    private final Type type;

    public BlockImpl(Sprite sprite, Position position, Type type) {
        super(sprite, position, new MovementImpl(), type.getDimension());
        this.type = type;

    }

    @Override
    public Type getType() {
        return this.type;
    }

}
