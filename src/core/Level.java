package core;

import java.util.List;

import model.entities.Block;
import model.entities.Tank;

public interface Level {

    List<Block> getMap();

    List<Tank> getEnemy();

}
