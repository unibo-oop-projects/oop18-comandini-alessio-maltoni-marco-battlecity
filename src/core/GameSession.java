package core;

import java.util.List;
import java.util.Queue;

import model.Player;
import model.World;

public class GameSession {
	
	private World world;
	private Queue<Level> levels;
	

	/**
	 * Setup a new game session used by game loop
	 * @param levels of the game taken from levelFile
	 * @param player a list of player setted from the menu
	 */
	public GameSession(Queue<Level> levels, List<Player> player) {
		super();
		this.levels = levels;
		this.world= new World(player);
	}



	/**
	 * Setup current level
	 */
	public void nextLevelSetup(){
		if(this.hasOtherLevel()) {
			Level current = levels.poll();
			this.world.setup(current.getMap(),current.getEnemy());
		}
	}
	
	/**
	 * 
	 * @return true if the level Queue have an other level inside
	 */
	public boolean hasOtherLevel(){
		return levels.iterator().hasNext();
	}
	
	
	

}
