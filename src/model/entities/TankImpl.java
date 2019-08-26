package model.entities;

import java.util.ArrayList;
import java.util.List;

import model.Movement;
import model.MovementImpl;
import model.Position;
import model.PositionImpl;
import model.entities.tankcomponents.TankComponent;
import enums.Sprite;

public class TankImpl extends AbstractGameEntity implements Tank {

	private final List<TankComponent> componentList;

	public TankImpl(final Sprite sprite, final Position position, final Movement movement) {
		super(sprite, position, movement);
		componentList = new ArrayList<>();

	}

	public TankImpl(Sprite sprite) {
		this(sprite, new PositionImpl(), new MovementImpl());
	}

	@Override
	public void shoot() {
		// TODO implement when buttet engine is ready

	}

	@Override
	public List<TankComponent> getComponents() {
		return this.componentList;
	}

	@Override
	public void updateState() {
		this.componentList.stream().forEach(TankComponent::useComponent);
		super.updateState();
	}

	@Override
	public Tank attach(final TankComponent component) {
		this.componentList.add(component);
		return this;
	}

}
