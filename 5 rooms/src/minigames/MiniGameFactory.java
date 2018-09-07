package minigames;

import java.util.LinkedList;
import game.Minigames.GAMES_ID;

import game.Minigames;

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
	
	public LinkedList<String> allNames() {
		LinkedList<String> names = new LinkedList<String>();
		for (GAMES_ID ID : GAMES_ID.values()){
			names.add(ID.toString());
		}
		return names;
	}
	
}
