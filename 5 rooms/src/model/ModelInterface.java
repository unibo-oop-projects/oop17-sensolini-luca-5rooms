package model;

import java.awt.event.MouseEvent;

import minigames.MiniGame;

public interface ModelInterface {

	public void tick();
	
	public int startGame(MiniGame game);

	public void keyPressed (int key);
	
	public void keyReleased (int key);
	
	public void mouseDragged(MouseEvent e);

	public void mouseMoved(MouseEvent e);
	
	public void mouseClicked(MouseEvent e);

}
