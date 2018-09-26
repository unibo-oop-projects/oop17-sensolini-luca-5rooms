package game;

import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.event.MouseEvent;

public class KillCount extends GameObject implements Listener{
	
	private int goal;

	public KillCount(int x, int y, ID id, int goal) {
		super(x, y, id);
		Controller.getInstance().listenDeletion(this);
		this.goal = goal;
	}

	@Override
	public void tick() {
		if(goal <= 0) Controller.getInstance().SuccessState();
	}

	@Override
	public void render(Graphics g) {
		g.drawString("Remaining : " + goal, x, y);
	}

	@Override
	public void keyPressed(int k) {
		// TODO Auto-generated method stub

	}

	@Override
	public void keyReleased(int k) {
		// TODO Auto-generated method stub

	}

	@Override
	public void mouseDragged(MouseEvent e) {
		// TODO Auto-generated method stub

	}

	@Override
	public void mouseMoved(MouseEvent e) {
		// TODO Auto-generated method stub

	}

	@Override
	public void mouseClicked(MouseEvent e) {
		// TODO Auto-generated method stub

	}

	@Override
	public Rectangle getBounds() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void notification() {
		goal--;
	}

}
