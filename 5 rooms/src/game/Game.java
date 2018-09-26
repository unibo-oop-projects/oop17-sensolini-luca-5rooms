package game;

import minigames.MiniGameFactory;

public class Game {

	private Controller controller;

	public Game (){
		controller = Controller.getInstance();
		MiniGameFactory factory = new MiniGameFactory();
		controller.addFromList(factory.increasingRecipe(true));
	}



	public static void main(String args []){
		new Game();
	}
}
