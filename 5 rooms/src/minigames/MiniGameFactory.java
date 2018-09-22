package minigames;

import java.util.LinkedList;
import java.util.Random;

import game.AngryBall;
import game.Controller;
import game.GunDirection;
import game.GunRotation;
import game.ID;
import game.Player;

public class MiniGameFactory {

	private static final int PWIDTH = 640, PHEIGHT = PWIDTH / 12 * 9;
	
	public enum GAMES_ID{
		
		Cube_Invaders(),
		Simon_says();
	}
	
	public void StartGame(GAMES_ID id, int difficulty){
		if(id == GAMES_ID.Cube_Invaders) {
			MiniGameImpl game = CreateGame(GAMES_ID.Cube_Invaders, difficulty);
			game.StartGame();
		}
		if(id == GAMES_ID.Simon_says) {
			MiniGameImpl game = CreateGame(GAMES_ID.Simon_says, difficulty);
			game.StartGame();
		}
	}		

	//SE VOLETE CREARE UN NUOVO GIOCO DOVETE CREARE UN METODO NUOVO COME QUESTO QUI SOTTO
	public MiniGameImpl CubeInvaders(int difficulty){
		MiniGameImpl game = new MiniGameImpl();
		game.addObject(new Player(PWIDTH/2-32, PHEIGHT/2-32, ID.Player));
		game.addObject(new GunDirection(PWIDTH/2-32, PHEIGHT/2-32, ID.Gun));
		Random rand = new Random();
		int  n = rand.nextInt(1000) + 1;
		for(int i = difficulty; i > 0; i--)
			game.addObject(new AngryBall(rand.nextInt(800), rand.nextInt(700), ID.Enemy));
		return game;
	}
	
	public MiniGameImpl SimonSays(int difficulty){
		MiniGameImpl game = new MiniGameImpl();
		game.addObject(new game.SimonSays(0, 0, ID.GUI, difficulty));
		return game;
	}
	
	//UNA VOLTA CREATO UN NUOVO METODO DI GIOCO DOVETE AGGIUNGERE UNA CHIAMATA AD ESSO QUI SOTTO (switch == id)
	public MiniGameImpl CreateGame(GAMES_ID id, int difficulty){
		switch(id.ordinal()){
		case 0:
			return CubeInvaders(difficulty);
		case 1:
			return SimonSays(difficulty);
		default:
			return CubeInvaders(difficulty);
		}
	}
	
	public LinkedList<String> allNames() {
		LinkedList<String> names = new LinkedList<String>();
		for (GAMES_ID ID : GAMES_ID.values()){
			names.add(ID.toString());
		}
		return names;
	}
	
}
