package model;

import java.util.List;

import model.entities.Block;
import model.entities.Tank;

public class World {
	
	private static final double HEIGHT =130;
	private static final double WEIGHT =130;
	

	private List<Block> blocks;
	private List<Tank> enemyTank;
	private List<Tank> player;
	

	public World(Tank player) {
		this.player.add(player);
	}


	public void setup(List<Block> map, List<Tank> enemy) {
		this.blocks= map;
		this.enemyTank= enemy;
	}
	

}
