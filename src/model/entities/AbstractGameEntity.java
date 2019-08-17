package model.entities;

import model.Movement;
import model.Position;

public abstract class AbstractGameEntity implements GameEntity {
	private Position position;
	private Movement movement;
	private String imagePath;
	
	
	
	public AbstractGameEntity(String imagePath, Position position, Movement movement) {
		this.imagePath = imagePath;
		this.position = position;
		this.movement = movement;
	}
	
	@Override
	public void updateState() {
		this.position.update(movement);
	}
	

	@Override
	public Position getActualPosition() {
		return this.position;
	}

	@Override
	public Movement getActualMovement() {
		return this.movement;
	}
	
	@Override
	public void setMovement(Movement newMovement) {
		this.movement=newMovement;
	}
	
	@Override
	public String getImagePath() {
		return this.imagePath;
	}

}
