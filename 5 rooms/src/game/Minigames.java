package game;

public class Minigames {
	
	public enum GAMES_ID{
		
		Cube_Invaders();
	}
	
	private static final int PWIDTH = 640, PHEIGHT = PWIDTH / 12 * 9;

	public Minigames() {
		// TODO Auto-generated constructor stub
	}
	
	public static void StartGame(GAMES_ID id){
		
		Controller.getInstance().addObject(new Player(PWIDTH/2-32, PHEIGHT/2-32, ID.Player));
		Controller.getInstance().addObject(new AngryBall(0, 0, ID.Enemy, Controller.getInstance()));	
	}

}
