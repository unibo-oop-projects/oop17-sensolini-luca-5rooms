package game;

import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

import model.Model;
import view.View;

//Cycles through every GameObject and renders them

public class Controller {
	
	//singleton instance
	private static Controller INSTANCE = null;
	
	private final View view;
	private final Model model;
	
	private LinkedList<GameObject> object = new LinkedList<GameObject>();
	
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
	
	public void keyPressed(int key){
		model.keyPressed(key);
	}
	
	public void keyReleased(int key){
		model.keyReleased(key);
	}
	
	public View getView(){
		return view;
	}
	
	public Model getModel(){
		return model;
	}
}
