package game;

import java.awt.Canvas;
import java.awt.event.MouseEvent;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

import minigames.MiniGame;
import model.Model;
import view.View;

//Cycles through every GameObject and renders them

public class Controller {
	
	//singleton instance
	private static Controller INSTANCE = null;
	
	private final View view;
	private final Model model;
	
	private LinkedList<GameObject> object = new LinkedList<GameObject>();
	private LinkedList<MiniGame> games = new LinkedList<MiniGame>();
	private Iterator<MiniGame> iterator = games.iterator();
	
	private Controller(){
        if (INSTANCE != null){
            throw new RuntimeException("Use getInstance() method to get the single instance of this class.");
        } else {
        	view = new View(this);
    		model = new Model(this);
        }
	}
	
	public static Controller getInstance(){
        if(INSTANCE == null){
        	INSTANCE = new Controller();
        }
        return INSTANCE;
    }
	
	public void addObject(GameObject object){
		this.object.add(object);
	}
	
	public void removeObject(GameObject object){
		this.object.remove(object);
	}
	
	public List<GameObject> getObject(ID id) {
		return object.stream().filter(o -> o.id == id).collect(Collectors.toList());
	}
	
	public List<GameObject> getAll(){
		return object;
	}
	
	public List<GameObject> getCollisionable(){
		return object.stream().filter(o -> o.getId() == ID.Player || o.getId() == ID.Enemy || o.getId() == ID.Bullet).collect(Collectors.toList());
	}
	
	public void keyPressed(int key){
		model.keyPressed(key);
	}
	
	public void keyReleased(int key){
		model.keyReleased(key);
	}
	
	public void mouseDragged(MouseEvent e) {
		model.mouseDragged(e);
	}

	public void mouseMoved(MouseEvent e) {
		model.mouseMoved(e);
	}
	
	public void mouseClicked(MouseEvent e){
		model.mouseClicked(e);
	}
	
	public View getView(){
		return view;
	}
	
	public Model getModel(){
		return model;
	}
	
	public void addGame(MiniGame game){
		games.add(game);
	}
	
	public void addFromList (List<MiniGame> list){
		list.forEach(g -> addGame(g));
	}
	
	public void playNext()throws NoSuchElementException{
		iterator.next().StartGame();
		view.start();
	}
	
	public void FailState() {
		System.exit(1);
	}
	
	public void SuccessState() {
		object.clear();
		view.stop();
		System.out.println("HAI VINTO!");
	}
	
	
	
}
