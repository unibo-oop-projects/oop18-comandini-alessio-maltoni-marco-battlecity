package model.entities;

import model.Movement;
import model.Position;

public interface Block extends GameEntity {
 
	Type getType();
	
	  public enum Type{
	    	WALL,
	    	IRON,
	    	GRASS,
	    	WATER,
	    	ICE;
	    }

}
