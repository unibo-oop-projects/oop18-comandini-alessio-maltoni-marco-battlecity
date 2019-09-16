package model.entities.tankcomponents;

import model.World;
import model.collision.CollisionUtils;
import model.common.Movement;
import model.common.MovementImpl;
import model.entities.Block;
import model.entities.Tank;

public final class CollisionComponent implements TankComponent {

    private final Tank attachedTank;
    private final World world;

    public CollisionComponent(final Tank attachedTank, final World world) {
        this.attachedTank = attachedTank;
        this.world = world;
    }

    @Override
    public void useComponent() {
        world.getWorldEntity().stream().filter(e -> e instanceof Block || e instanceof Tank).forEach(block -> {
            if (!(block instanceof Block && (((Block) block).getType().equals(Block.Type.GRASS)
                    || ((Block) block).getType().equals(Block.Type.ICE)))) {
                if (CollisionUtils.collide(attachedTank, block)) {
                    this.attachedTank.setMovement(new MovementImpl());
                }
            }
        });

        if (CollisionUtils.collideWithBorder(this.attachedTank, World.HEIGHT_BORDER, World.WEIGHT_BORDER)) {
            this.attachedTank.setMovement(new MovementImpl());
        }

    }

}
