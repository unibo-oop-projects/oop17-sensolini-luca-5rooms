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
		handler.keyPressed(key);
	}
	
	public void keyReleased(KeyEvent e){
		int key = e.getKeyCode();
		handler.keyReleased(key);
	}

}
