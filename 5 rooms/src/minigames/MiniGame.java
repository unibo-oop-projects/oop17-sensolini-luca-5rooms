package minigames;

import game.Controller;

public interface MiniGame {
	
	
	public int StartGame(Controller controller);
	
	public String getName();
	
	public int getGameID();

}
