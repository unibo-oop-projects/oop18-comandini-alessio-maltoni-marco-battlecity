package model.command;

public class MoveLeftCommand extends AbstractMovementCommand implements Command {

    public MoveLeftCommand() {
        super(Direction.LEFT);
    }

}
