package game;

import minigames.MiniGame;
import minigames.MiniGameFactory;
import view.GUIView;

public class Game {

	private Controller controller;
	private Menu menu;

	public Game (){
		//menu = new Menu(handler);
		GUIView gui = new GUIView();
		controller = Controller.getInstance();
		MiniGameFactory factory = new MiniGameFactory();
		controller.addFromList(factory.increasingRecipe(true));
	}



	public static void main(String args []){
		new Game();
	}
}
