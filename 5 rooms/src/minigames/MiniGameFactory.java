package minigames;

import java.util.LinkedList;
import java.util.Random;

import game.AngryBall;
import game.Controller;
import game.ID;
import game.Player;

public class MiniGameFactory {

	private static final int PWIDTH = 640, PHEIGHT = PWIDTH / 12 * 9;
	
	private final LinkedList<MiniGame> list;
	
	public enum GAMES_ID{
		
		Cube_Invaders(),
		Simon_says();
	}
	
	
	
	public static void StartGame(GAMES_ID id, int difficulty){
		if(id == GAMES_ID.Cube_Invaders) {
			MiniGameImpl game = new MiniGameImpl();
			game.addObject(new Player(PWIDTH/2-32, PHEIGHT/2-32, ID.Player));
			Random rand = new Random();
			int  n = rand.nextInt(1000) + 1;
			for(int i = difficulty; i > 0; i--)
			game.addObject(new AngryBall(rand.nextInt(800) + 1, rand.nextInt(700) + 1, ID.Enemy, Controller.getInstance()));
			game.StartGame();
		} 
			
	}		

	public MiniGameFactory() {
		list = new LinkedList();
	}

	
	public LinkedList<String> allNames() {
		LinkedList<String> names = new LinkedList<String>();
		for (GAMES_ID ID : GAMES_ID.values()){
			names.add(ID.toString());
		}
		return names;
	}
	
}
