package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

import enums.Sprite;
import model.command.Command;
import model.common.Position;
import model.common.PositionImpl;
import model.enemy.Enemy;
import model.entities.Tank;
import model.entities.TankImpl;
import model.entities.tankcomponents.InputComponent;

public final class PlayerImpl implements Player {
    private final Position initialPosition;
    private int points;
    private int life;
    private final Tank playerTank;
    private List<Enemy> currentKilledTank;

    public PlayerImpl(final int life, final Tank playerTank) {
        this.playerTank = playerTank;
        this.initialPosition = new PositionImpl(playerTank.getActualPosition());
        this.points = 0;
        this.life = life;
        this.currentKilledTank = new ArrayList<>();
    }

    @Override
    public Tank getTank() {
        return this.playerTank;
    }

    @Override
    public int getPoints() {
        return this.points;
    }

    @Override
    public int getLife() {
        return this.life;
    }

    @Override
    public void initializeTankPosition() {
        this.playerTank.setPosition(initialPosition);
    }

    @Override
    public List<Enemy> getKilledTank() {
        return this.currentKilledTank;
    }

}
