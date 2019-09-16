package model.world.event;

import model.Event;
import model.entities.Block;

public class BlockDestroyEvent extends Event {

    private final Block block;

    public BlockDestroyEvent(Block block) {
        this.block = block;
    }

    public Block getBlock() {
        return block;
    }

}
