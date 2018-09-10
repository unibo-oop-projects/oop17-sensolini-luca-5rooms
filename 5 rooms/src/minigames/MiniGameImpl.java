package minigames;

import java.util.LinkedList;

import game.Controller;
import game.GameObject;

public class MiniGameImpl implements MiniGame {
	
	private LinkedList<GameObject> gObjects = new LinkedList<GameObject>();

	@Override
	public int StartGame() {
		gObjects.stream().forEach(o ->Controller.getInstance().addObject(o));
		return 0;
	}

	@Override
	public String getName() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int getGameID() {
		// TODO Auto-generated method stub
		return 0;
	}
	
	public String asString() {
		return gObjects.toString();
	}
	
	public void addObject(GameObject o) {
		gObjects.add(o);
	}

}
