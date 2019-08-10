package model;

public class MovementImpl implements Movement {
	
	private double xMovement;
	private double yMovement;
	
	
	
	@Override
	public void setMovement(double xMovement,double yMovement) {
		this.xMovement=xMovement;
		this.yMovement=yMovement;

	}

	@Override
	public double getXMovement() {
		return this.xMovement;
	}

	@Override
	public double getYMovement() {
		return this.yMovement;
	}

}
