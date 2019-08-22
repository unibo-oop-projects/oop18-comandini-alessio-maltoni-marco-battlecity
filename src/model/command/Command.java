package model.command;

import model.entities.Tank;

public interface Command {
	
	public void execute(Tank tank);

}
