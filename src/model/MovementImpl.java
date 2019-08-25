package model;

public class MovementImpl implements Movement {

    private static final double DEFAULT_POSITION = 0;
    private double xMovement;
    private double yMovement;

    public MovementImpl(final double xMovement, final double yMovement) {
        super();
        this.xMovement = xMovement;
        this.yMovement = yMovement;
    }

    public MovementImpl() {
        this(DEFAULT_POSITION, DEFAULT_POSITION);
    }

    @Override
    public void setMovement(final double xMovement, final double yMovement) {
        this.xMovement = xMovement;
        this.yMovement = yMovement;

    }

    @Override
    public double getXMovement() {
        return this.xMovement;
    }

    @Override
    public double getYMovement() {
        return this.yMovement;
    }

    @Override
    public void mul(final double speed) {
        this.xMovement = this.xMovement * speed;
        this.yMovement = this.yMovement * speed;
    }

}
