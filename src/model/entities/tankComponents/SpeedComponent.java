package model.entities.tankComponents;

import model.entities.Tank;
import model.entities.tankComponents.TankComponent;

public class SpeedComponent implements TankComponent {

	private static final double DEFAULT_SPEED_BOOSTER = 2;
	final Tank attachedTank;
	final private double speed;

	public SpeedComponent(Tank attachedTank) {
		this(attachedTank, DEFAULT_SPEED_BOOSTER);
	}

	public SpeedComponent(Tank attachedTank, double speed) {
		super();
		this.attachedTank = attachedTank;
		this.speed = speed;
	}

	@Override
	public void useComponent() {
		this.attachedTank.getActualMovement().mul(speed);
	}

}
