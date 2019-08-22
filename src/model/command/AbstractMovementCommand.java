package model.command;

import model.entities.Tank;

public class AbstractMovementCommand implements Command {
	
	Direction direction;
	
	public AbstractMovementCommand(Direction direction) {
		this.direction = direction;
	}

	@Override
	public void execute(Tank tank) {
		tank.getActualMovement().setMovement(direction.getX(),direction.getY());

	}

}
