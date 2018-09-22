package minigames;

import java.util.LinkedList;

import game.GameObject;

public interface MiniGame {
	
	public int StartGame();
	
	public LinkedList<GameObject> getObjects();

}
