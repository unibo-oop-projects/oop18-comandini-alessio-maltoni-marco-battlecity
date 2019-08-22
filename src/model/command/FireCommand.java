package model.command;

import model.entities.Tank;

public class FireCommand implements Command {

	@Override
	public void execute(Tank tank) {
		tank.shoot();

	}

}
