package model.entities;

import model.Movement;
import model.Position;
import enums.Sprite;

public interface GameEntity {

    Position getActualPosition();

    Movement getActualMovement();

    void setMovement(Movement newMovement);

    void setPosition(Position initialPosition);

    void updateState();

    Sprite getSprite();

    void setSprite(Sprite sprite);
}
