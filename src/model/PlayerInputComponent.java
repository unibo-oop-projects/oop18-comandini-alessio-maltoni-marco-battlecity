package model;

import java.util.Queue;

import model.entities.Tank;
import model.entities.tankComponents.TankComponent;

public class PlayerInputComponent implements TankComponent {
	Tank attachedTank;
	Queue<Command> playerCommand;

	public PlayerInputComponent(Queue<Command> playerCommand, Tank playerTank) {
		attachedTank = playerTank;
		this.playerCommand= playerCommand;
	}

	@Override
	public void useComponent() {
		//TODO Implements working use component code

	}

}
