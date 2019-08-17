package model.entities;

import model.Movement;
import model.Position;

public interface GameEntity {
	public String getImagePath();
	public Position getActualPosition();
	public Movement getActualMovement();
	public 	void setMovement(Movement newMovement);
	public void updateState();
}
