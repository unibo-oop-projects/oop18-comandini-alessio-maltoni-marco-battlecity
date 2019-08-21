package model;

import model.entities.Tank;

public interface Player {
	
	public Tank getTank();
	public int getPoints();
	public int getLife();

}
