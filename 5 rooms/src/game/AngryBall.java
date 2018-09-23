package game;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.event.MouseEvent;

public class AngryBall extends GameObject {
	
	public static final int ENEMY_WIDTH = 24;
	public static final int ENEMY_HEIGHT = 24;
	
	private static final int XSPEED = 1;
	private static final int YSPEED = 1;
	
	private GameObject player;

	public AngryBall(int x, int y, ID id) {
		super(x, y, id);
		
	}

	@Override
	public void tick() {
		
		if(player == null){
			player = Controller.getInstance().getObject(ID.Player).get(0);
		}
		
		homeIn();
		x += velX;
		y += velY;
		if(velX > 0) velX--;
		if(velX < 0) velX++;
		if(velY > 0) velY--;
		if(velY < 0) velY++;
		
		
	}

	@Override
	public void render(Graphics g) {
		g.setColor(Color.red);
		g.fillRect(x, y, ENEMY_WIDTH, ENEMY_HEIGHT);

	}

	@Override
	public void keyPressed(int k) {
		// TODO Auto-generated method stub
		
	}
	
	public void keyReleased(int k) {
		
	}
	
	private void homeIn() {
		if(player.x > this.x) velX += XSPEED;
		else if (player.x < this.x) velX -= XSPEED;
		
		if(player.y > this.y) velY += YSPEED;
		else if (player.y < this.y) velY -= YSPEED;
	}

	@Override
	public void mouseDragged(MouseEvent e) {
	}

	@Override
	public void mouseMoved(MouseEvent e) {	
	}

	@Override
	public void mouseClicked(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public Rectangle getBounds() {
		return new Rectangle(x, y, ENEMY_WIDTH, ENEMY_HEIGHT);
	}
	
	public void explode(){
		//fai cosa esplosiva
		Controller.getInstance().removeObject(this);
	}


}
