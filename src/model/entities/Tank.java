package model.entities;

import java.util.List;

import model.entities.tankComponents.TankComponent;

public interface Tank extends GameEntity {
	public void shoot();
	public List<TankComponent> getComponents();
	public void attach(TankComponent component);
}
