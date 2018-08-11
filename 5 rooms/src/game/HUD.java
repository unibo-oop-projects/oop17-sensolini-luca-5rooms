package game;

import java.awt.Color;
import java.awt.Graphics;

public class HUD {
	
	public static int HEALTH = 100;

	public HUD() {
		// TODO Auto-generated constructor stub
	}
	
	public void tick(){
		
	}

	public void render(Graphics g){
		g.setColor(Color.LIGHT_GRAY);
		g.fillRect(15, 15, 200, 32);
		g.drawString("Scritta", 15, 15);
		
	}
}
