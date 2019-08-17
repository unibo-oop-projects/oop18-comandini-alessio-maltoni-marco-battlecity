package core;


public interface GameLoop {
	
	
	public void setup();
	
	public void mainLoop();
	
	void processInput();
	
	void updateGame(int elapsed);
	
	void render();

}
