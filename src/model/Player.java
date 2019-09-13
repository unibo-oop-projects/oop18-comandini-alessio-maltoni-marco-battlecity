package model;

import java.util.List;

import model.enemy.Enemy;
import model.entities.Tank;

public interface Player {

    Tank getTank();

    int getPoints();

    int getLife();

    void initializeTankPosition();

    List<Pair<Enemy, Integer>> getKilledTank();

}
