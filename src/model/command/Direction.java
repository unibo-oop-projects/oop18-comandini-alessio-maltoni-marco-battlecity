package model.command;

public enum Direction {
	UP(1,0),
	DOWN(-1,0),
	LEFT(0,-1),
	RIGHT(0,1);

	
	private double x;
	private double y;

	private Direction(double x, double y){
		this.x= x;
		this.y= y;
	}
	public double getX() {
		return this.x;
	}
	
	public double getY() {
		return this.y;
	}
}
