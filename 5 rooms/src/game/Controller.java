package game;

import java.awt.Graphics;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

//Cycles through every GameObject and renders them

public class Controller {
	
	LinkedList<GameObject> object = new LinkedList<GameObject>();
	
	public void tick(){
		object.forEach(o -> o.tick() );
	}
	
	public void render(){
		
	}

	public void render(Graphics g){
		object.forEach(o -> o.render(g) );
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
}
