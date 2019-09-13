package model;

import java.util.ArrayList;
import java.util.List;

import model.common.Position;
import model.common.PositionImpl;
import model.enemy.Enemy;
import model.entities.Tank;

public final class PlayerImpl implements Player {
    private final Position initialPosition;
    private int points;
    private int life;
    private final Tank playerTank;
    private final List<Pair<Enemy, Integer>> currentKilledTank;

    public PlayerImpl(final int life, final Tank playerTank) {
        this.playerTank = playerTank;
        this.initialPosition = new PositionImpl(playerTank.getActualPosition());
        this.points = 0;
        this.life = life;
        this.currentKilledTank = new ArrayList<>();
        // Initialize the list with default value
        this.currentKilledTank.add(new Pair<>(Enemy.NORMAL, 0));
        this.currentKilledTank.add(new Pair<>(Enemy.FAST, 0));
        this.currentKilledTank.add(new Pair<>(Enemy.POWER, 0));
        this.currentKilledTank.add(new Pair<>(Enemy.ARMORED, 0));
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
    public List<Pair<Enemy, Integer>> getKilledTank() {
        return this.currentKilledTank;
    }

}
