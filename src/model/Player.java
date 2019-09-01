package model;

import model.entities.Tank;

public interface Player {

    Tank getTank();

    int getPoints();

    int getLife();

    void initializeTankPosition();

}
