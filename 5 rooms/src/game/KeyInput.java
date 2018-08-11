package game;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class KeyInput extends KeyAdapter{
	
	private Controller handler;

	public KeyInput(Controller handler) {
		this.handler = handler;
	}
	
	public void keyPressed(KeyEvent e){
		int key = e.getKeyCode();
		handler.object.forEach(o -> o.keyPressed(key));
	}
	
	public void keyReleased(KeyEvent e){
		int key = e.getKeyCode();
		handler.object.forEach(o -> o.keyReleased(key));
	}

}
