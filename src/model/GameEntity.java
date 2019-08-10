package model;

public interface GameEntity {
	public Position getActualPosition();
	public Movement getActualMovement();
	public 	void setMovement(Movement newMovement);
	public void updateState();
}
