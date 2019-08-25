package model.entities;

public interface Bullet extends GameEntity {

    Tank getOwner();

    Power getPower();

    enum Power {
        NORMAL, ARMOR_PIERCING
    }

}
