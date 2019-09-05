package test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.LinkedList;
import java.util.Queue;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;

import enums.Sprite;
import model.MovementImpl;
import model.Player;
import model.PlayerImpl;
import model.PositionImpl;
import model.World;
import model.command.Command;
import model.enemy.Enemy;
import model.entities.BlockImpl;

class TestWorld {
    private static final int ONE_PLAYER = 1;
    private static final int TWO_PLAYERS = 2;

    private World world;
    private final Queue<Command> playerCommand = new LinkedList<Command>();
    private final Player player = new PlayerImpl(2, playerCommand, new PositionImpl(), new MovementImpl(),
            Sprite.PLAYER_TANK_YELLOW);

    @Test
    void testOnePlayer() {
        world = new World(Stream.generate(() -> player).limit(ONE_PLAYER).collect(Collectors.toList()));
        assertEquals(ONE_PLAYER, world.getWorldEntity().size());
    }

    @Test
    void testTwoPlayers() {
        world = new World(Stream.generate(() -> player).limit(TWO_PLAYERS).collect(Collectors.toList()));
        assertEquals(TWO_PLAYERS, world.getWorldEntity().size());
    }

    @Test
    void testGameEntities() {
        world = new World(Stream.generate(() -> player).limit(5).collect(Collectors.toList()));
        world.setup(
                Stream.generate(() -> new BlockImpl(Sprite.BLOCK_BRICK, new PositionImpl(), new MovementImpl()))
                        .limit(2).collect(Collectors.toList()),
                Stream.generate(() -> Enemy.ARMORED).limit(2).collect(Collectors.toList()));
        assertEquals(9, world.getWorldEntity().size());
    }

    @Test
    void testUpdateState() {
        world = new World(Stream.generate(() -> player).limit(5).collect(Collectors.toList()));
        world.setup(
                Stream.generate(() -> new BlockImpl(Sprite.BLOCK_BRICK, new PositionImpl(), new MovementImpl()))
                        .limit(2).collect(Collectors.toList()),
                Stream.generate(() -> Enemy.ARMORED).limit(2).collect(Collectors.toList()));
        world.updateState();
    }

}
