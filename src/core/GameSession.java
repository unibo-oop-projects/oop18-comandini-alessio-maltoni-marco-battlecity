package core;

import java.util.Queue;

import model.World;
import model.entities.Tank;

public class GameSession {
	
	private World world;
	private Queue<Level> levels;
	

	
	public GameSession(Queue<Level> levels, Tank player) {
		super();
		this.levels = levels;
		this.world= new World(player);
	}



	/**
	 * Setup current level
	 */
	void nextLevelSetup(){
		if(levels.iterator().hasNext()) {
			Level current = levels.poll();
			this.world.setup(current.getMap(),current.getEnemy());
		}
	}
	
	
	

}
