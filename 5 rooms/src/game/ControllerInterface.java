package game;

import java.awt.event.MouseEvent;
import java.util.List;
import minigames.MiniGame;
import model.Model;
import view.View;

public interface ControllerInterface {
	
	public void addObject(GameObject o);
	
	public void removeObject(GameObject o);
	
	public List<GameObject> getObject(ID id);
	
	public List<GameObject> getAll();
	
	public List<GameObject> getCollisionable();
	
	public void keyPressed(int key);
	
	public void keyReleased(int key);
	
	public void mouseDragged(MouseEvent e);

	public void mouseMoved(MouseEvent e);
	
	public void mouseClicked(MouseEvent e);
	
	public View getView();
	
	public Model getModel();
	
	public void addGame(MiniGame game);
	
	public void addFromList (List<MiniGame> list);
	
	public void playNext();
	
	public void FailState();
	
	public void SuccessState();
	
	public void menuHide();
	
	public void menuShow();

	public void listenDeletion(Listener l);
	
}
