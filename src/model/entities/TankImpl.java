package model.entities;

import java.util.List;

import model.Movement;
import model.Position;
import model.Sprite;
import model.entities.tankComponents.TankComponent;

public class TankImpl extends AbstractGameEntity implements Tank {

	List<TankComponent> componentList;
	
	public TankImpl(Sprite Sprite, Position position, Movement movement) {
		super(Sprite, position, movement);
		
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
	public void attach(TankComponent component) {
		this.componentList.add(component)
;		
	}

}
