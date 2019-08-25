package model.entities;

import java.util.ArrayList;
import java.util.List;

import model.Movement;
import model.Position;
import model.entities.tankcomponents.TankComponent;
import enums.Sprite;

public class TankImpl extends AbstractGameEntity implements Tank {

    private final List<TankComponent> componentList;

    public TankImpl(final Sprite sprite, final Position position, final Movement movement) {
        super(sprite, position, movement);
        componentList = new ArrayList<>();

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
    public void attach(final TankComponent component) {
        this.componentList.add(component);
    }

}
