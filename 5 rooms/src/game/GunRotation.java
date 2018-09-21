package game;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.event.MouseEvent;
import java.lang.Math;

public class GunRotation extends GameObject {
	
	public static final int RADIUS = 45;
	public static final int RADIALV = 3;
	
	private int degrees;
	private int radians;
	private GameObject player;

	public GunRotation(int x, int y, ID id) {
		super(x, y, id);
		degrees = 0;
	}

	@Override
	public void tick() {
		
		degrees = (degrees + RADIALV) % 360;
		radians = (int)Math.toRadians(degrees);
		if(player == null){
			player = Controller.getInstance().getObject(ID.Player).get(0);
		}
		
		this.x = (player.x + 1 + (Player.PWIDTH /2)) + (int)(RADIUS * Math.cos(radians));
		this.y = (player.y + 1 + (Player.PHEIGHT /2)) + (int)(RADIUS * Math.sin(radians));
		
	}

	@Override
	public void render(Graphics g) {
		g.setColor(Color.cyan);
		g.fillRect(x, y, 10, 10);
	}

	@Override
	public void keyPressed(int k) {
	}

	@Override
	public void keyReleased(int k) {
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
		// TODO Auto-generated method stub
		return null;
	}

}
