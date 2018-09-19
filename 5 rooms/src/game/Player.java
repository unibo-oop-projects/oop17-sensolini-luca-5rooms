package game;

import java.awt.Color;
import java.awt.Graphics;

public class Player extends GameObject {
	
	public static final int PWIDTH = 32;
	public static final int PHEIGHT = 32;

	public Player(int x, int y, ID id) {
		super(x, y, id);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void tick() {
		x += velX;
		y += velY;
		if(velX > 0) velX--;
		if(velX < 0) velX++;
		if(velY > 0) velY--;
		if(velY < 0) velY++;
	}

	@Override
	public void render(Graphics g) {
		g.setColor(Color.white);
		g.fillRect(x, y, PWIDTH, PHEIGHT);

	}
	
	public void keyPressed(int k){
		switch(k){
		case 65: ;
		case 97: velX -= 10;
					break;
		case 68: ;
		case 100: velX += 10;
					break;
		case 83: ;
		case 115: velY += 10;
					break;
					
		case 87 :  ;
		case 119 : velY -= 10;
					break;
		
		}
	}

	public void keyReleased(int k) {
		
	}
}
