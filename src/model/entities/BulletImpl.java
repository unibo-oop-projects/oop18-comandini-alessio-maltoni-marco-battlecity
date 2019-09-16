package model.entities;

import enums.Sprite;
import model.World;
import model.collision.CollisionUtils;
import model.common.Dimension;
import model.common.DimensionImpl;
import model.common.Movement;
import model.common.Position;
import model.event.world.BlockDestroyEvent;
import model.event.world.BulletDestroyEvent;
import model.event.world.TankDestroyEvent;

public class BulletImpl extends AbstractGameEntity implements Bullet {

    private static final Dimension DEFAULT_BULLET_DIMENSION = new DimensionImpl(0.4, 0.4);
    private final Power power;
    private final Tank attachedTank;
    private final World world;

    public BulletImpl(final Position position, final Movement movement, final Power power, final Tank attacchedTank,
            final World world) {
        super(Sprite.BULLET, position, movement, DEFAULT_BULLET_DIMENSION);
        this.power = power;
        this.attachedTank = attacchedTank;
        this.world = world;
    }

    @Override
    public void updateState() {
        world.getWorldEntity().stream().forEach(e -> {
            if (!this.getAttachedTank().equals(e) && CollisionUtils.collide(this, e)) {
                if (e instanceof Block) {
                    if (((Block) e).getType().equals(Block.Type.WALL)
                            || ((Block) e).getType().equals(Block.Type.BASE)) { // Elimino il muro di mattoni o la base
                                                                                // se vengono
                                                                                // colpiti
                        this.world.notifyEvent(new BlockDestroyEvent((Block) e));
                        this.world.notifyEvent(new BulletDestroyEvent(this));
                    }
                    if (((Block) e).getType().equals(Block.Type.IRON)) { // Posso rompere l'acciao se il proiettile è
                                                                         // perforante
                        if (this.getPower().equals(Bullet.Power.ARMOR_PIERCING)) {
                            this.world.notifyEvent(new BlockDestroyEvent((Block) e));
                        }
                        this.world.notifyEvent(new BulletDestroyEvent(this));
                    }

                }
                if (e instanceof Tank) { // Elimino il nemico e il proiettile che lo ha colpito
                    this.world.notifyEvent(new TankDestroyEvent((Tank) e, this));
                    this.world.notifyEvent(new BulletDestroyEvent(this));
                }
                if (e instanceof Bullet) { // Elimino tutti e due i proiettili
                    this.world.notifyEvent(new BulletDestroyEvent(this));
                    this.world.notifyEvent(new BulletDestroyEvent((Bullet) e));
                }

            }
        });
        if (CollisionUtils.collideWithBorder(this, World.HEIGHT_BORDER, World.WEIGHT_BORDER)) {
            this.world.notifyEvent(new BulletDestroyEvent(this));
        }
        super.updateState();
    }

    @Override
    public Power getPower() {
        return this.power;
    }

    @Override
    public Tank getAttachedTank() {
        return this.attachedTank;
    }

}
