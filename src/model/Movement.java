package model;

public interface Movement {
	void setMovement(double xMovement, double yMovement);
	public double getXMovement();
	public double getYMovement();
	void mul(double speed);
	

	
}
