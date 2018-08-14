package minigames;

import java.util.LinkedList;

public class MiniGameFactory {
	
	public final static int GAMES = 1;
	
	private final LinkedList<MiniGame> list;

	public MiniGameFactory() {
		list = new LinkedList();
	}

	public LinkedList<MiniGame> allOrdered() {
		list.add(new CubeInvaders(4));
		return list;
	}
	
}
