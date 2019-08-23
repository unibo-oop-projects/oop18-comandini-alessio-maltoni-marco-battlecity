package model;

import model.entities.GameEntity;

public interface Block extends GameEntity {
	
	public enum Type {
		BRICKS,
		IRON,
		FOREST,
		WATER,
		ICE
	}

	Block.Type getType();

}
