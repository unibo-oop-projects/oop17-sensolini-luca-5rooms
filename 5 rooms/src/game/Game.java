package game;

import minigames.MiniGame;
import minigames.MiniGameFactory;
import minigames.MiniGameFactory.GAMES_ID;
import view.GUIView;

public class Game {

	private Controller controller;
	private Menu menu;

	public Game (){
		//menu = new Menu(handler);
		
		controller = Controller.getInstance();
		MiniGameFactory factory = new MiniGameFactory();
		controller.addFromList(factory.increasingRecipe(true));
		//factory.StartGame(GAMES_ID.Cube_Invaders, 4);
	}



	public static void main(String args []){
		new Game();
	}
}
