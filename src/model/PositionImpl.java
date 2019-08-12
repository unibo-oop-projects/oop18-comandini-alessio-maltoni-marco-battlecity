package model;

public class PositionImpl implements Position {

	private double xPosition;
	private double yPosition;

	@Override
	public double getX() {
		return this.xPosition;
	}

	@Override
	public double gety() {
		return this.yPosition;
	}

	@Override
	public void update(Movement movement) {
		this.sum(movement.getXMovement(),movement.getYMovement());
	}

	private void sum(double xMovement, double yMovement) {
		this.xPosition= this.xPosition+xMovement;
		this.yPosition= this.yPosition+yMovement;
		
	}
	
	

}
