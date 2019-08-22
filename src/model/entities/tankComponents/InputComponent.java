package model.entities.tankComponents;

import java.util.Queue;

import model.command.Command;
import model.entities.Tank;

public class InputComponent implements TankComponent {
	Tank attachedTank;
	Queue<Command> commands;

	public InputComponent(Queue<Command> commands, Tank attachedTank) {
		this.attachedTank = attachedTank;
		this.commands= commands;
	}

	@Override
	public void useComponent() {
		if(!commands.isEmpty()) {
			commands.poll().execute(attachedTank);
		}
	}

}
