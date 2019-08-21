package model.entities;

import model.Movement;
import model.Position;
import model.Sprite;

public interface GameEntity {

	public Position getActualPosition();
	public Movement getActualMovement();
	public 	void setMovement(Movement newMovement);
	public void updateState();
	public Sprite getSprite();
}
