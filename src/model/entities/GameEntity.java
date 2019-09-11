package model.entities;

import model.common.Dimension;
import model.common.Movement;
import model.common.Position;
import enums.Sprite;

public interface GameEntity {

    Position getActualPosition();

    Movement getActualMovement();

    void setMovement(Movement newMovement);

    void setPosition(Position initialPosition);

    void updateState();

    Sprite getSprite();

    void setSprite(Sprite sprite);

    Dimension getDimension();
}
