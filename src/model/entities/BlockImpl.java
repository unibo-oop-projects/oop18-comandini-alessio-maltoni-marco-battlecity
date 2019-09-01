package model.entities;

import enums.Sprite;
import model.Movement;
import model.Position;

public class BlockImpl extends AbstractGameEntity implements Block {

    private final Type type;

    public BlockImpl(Sprite sprite, Position position, Movement movement, Type type) {
        super(sprite, position, movement);
        this.type = type;

    }

    @Override
    public Type getType() {
        return this.type;
    }

}
