package core;

public interface GameLoop {

    void setup();

    void mainLoop();

    void processInput();

    void updateGame(int elapsed);

    void render();

}
