package model.entities;

import java.util.List;

import model.entities.tankcomponents.TankComponent;

public interface Tank extends GameEntity {
    void shoot();

    List<TankComponent> getComponents();

    Tank attach(TankComponent component);

}
