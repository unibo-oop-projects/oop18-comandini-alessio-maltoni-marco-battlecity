package model.entities;

import model.Movement;
import model.Position;
import model.Sprite;

public abstract class AbstractGameEntity implements GameEntity {
	private Position position;
	private Movement movement;
	private Sprite sprite;
	
	
	
	public AbstractGameEntity(Sprite sprite, Position position, Movement movement) {
		this.sprite = sprite;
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
	public Sprite getSprite() {
		return this.sprite;
	}

}
