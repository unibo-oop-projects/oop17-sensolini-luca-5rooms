package minigames;

import game.AngryBall;
import game.Controller;
import game.ID;
import game.Player;

public class CubeInvaders implements MiniGame {
	
	private static final int GAMEID = 1;
	private static final int PWIDTH = 640, PHEIGHT = PWIDTH / 12 * 9;
	private static final String NAME = "Cube Invaders";
	
	private final int difficulty;
	
	

	public CubeInvaders(int difficulty) {
		this.difficulty = difficulty;
	}

	@Override
	public int StartGame(Controller controller) {
		controller.addObject(new Player(PWIDTH/2-32, PHEIGHT/2-32, ID.Player));
		controller.addObject(new AngryBall(0, 0, ID.Enemy, controller));	
		return 0;
	}

	@Override
	public String getName() {
		return NAME;
	}
	
	public int getGameID() {
		return GAMEID;
	}

}
