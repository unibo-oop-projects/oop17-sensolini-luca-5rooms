package game;

import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.event.MouseEvent;

public abstract class GameObject {

	protected int x, y;
	protected ID id;
	protected double velX, velY;
	
	public GameObject(int x, int y, ID id){
		this.x = x;
		this.y = y;
		this.id = id;
	}
	
	public abstract void tick();
	
	public abstract void render(Graphics g);
	
	public void keyPressed(int k){
		
	}
	
	public void keyReleased(int k){
		
	}
	
	public void mouseDragged(MouseEvent e){
		
	}

	public void mouseMoved(MouseEvent e){
		
	}
	
	public void mouseClicked(MouseEvent e){
		
	}
	
	public abstract Rectangle getBounds();
	
	public void setX(int x){
		this.x = x;
	}
	
	public int getX(){
		return x;
	}
	
	public void setY(int y){
		this.y = y;
	}
	
	public int getY(){
		return y;
	}
	
	public void setId(ID id){
		this.id = id;
	}
	
	public ID getId(){
		return id;
	}
	
	public void setVelocityX(int velX){
		this.velX = velX;
	}
	
	public double getVelX(){
		return velX;
	}
	
	public void setVelocityY(int velY){
		this.velY = velY;
	}
	
	public double getVelY(){
		return velY;
	}
	
	public void die(){
		Controller.getInstance().removeObject(this);
	}
}
