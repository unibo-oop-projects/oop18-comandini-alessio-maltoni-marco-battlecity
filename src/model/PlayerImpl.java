package model;

import java.util.Queue;

import enums.Sprite;
import model.command.Command;
import model.entities.Tank;
import model.entities.TankImpl;
import model.entities.tankComponents.InputComponent;

public class PlayerImpl implements Player {
	
	private int points;
	private int life;
	Tank playerTank;

	
	public PlayerImpl(int life, Queue<Command> playerCommand, Position position, Movement movement, Sprite sprite) {
		this.playerTank= new TankImpl(sprite, position, movement);
		this.playerTank.attach(new InputComponent(playerCommand,playerTank));
		this.points=0;
		this.life=life;
	}

	@Override
	public Tank getTank() {
		return this.playerTank;
	}

	@Override
	public int getPoints() {
		return this.points;
	}

	@Override
	public int getLife() {
		return this.life;
	}
	

}
