package model.entities;

public interface Block extends GameEntity {

    Type getType();

    enum Type {
        WALL, IRON, GRASS, WATER, ICE, BASE;
    }

}
