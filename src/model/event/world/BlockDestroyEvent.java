package model.event.world;

import model.entities.Block;

public class BlockDestroyEvent extends WorldEvent {

    private final Block block;

    public BlockDestroyEvent(Block block) {
        this.block = block;
    }

    public Block getBlock() {
        return block;
    }

}
