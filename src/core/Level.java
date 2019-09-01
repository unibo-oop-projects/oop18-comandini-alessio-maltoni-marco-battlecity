package core;

import java.util.List;
import java.util.Queue;

import model.Enemy;
import model.entities.Block;

public interface Level {

    List<Block> getMap();

    Queue<Enemy> getEnemy();

}
