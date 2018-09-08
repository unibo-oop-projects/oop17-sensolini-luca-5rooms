package view;

import java.awt.Canvas;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.image.BufferStrategy;

import javax.swing.JFrame;

import game.Controller;
import game.HUD;
import game.Window;
import game.KeyInput;

public class View extends Canvas implements Runnable, ViewInterface {

	private static final long serialVersionUID = 6688505729253666938L;
	private static final int WIDTH = 640, HEIGHT = WIDTH / 12 * 9;
	private static final int MILLISECONDSPERDRAW = 40;
	
	private final Controller controller;
	
	private Thread thread;
	private boolean running = false;
	private HUD hud;
	

	public View (Controller controller){
		this.controller = controller;
		JFrame frame = new JFrame();
		frame.add(new Window(WIDTH, HEIGHT, "5 Rooms", this));
		hud = new HUD();
		this.addKeyListener(new KeyInput(controller));
	}

	public synchronized void start(){
		thread = new Thread(this);
		thread.start();
		running = true;
	}

	public synchronized void stop(){
		try{
			thread.join();
			running = false;
		}catch(Exception e){
			e.printStackTrace();
		}
		
	}
	
	public synchronized void run(){
		this.requestFocus();
		
		while(running){
			render();
			try {
				this.wait(MILLISECONDSPERDRAW);
			}catch(Exception e){
				e.printStackTrace();
			}
		}
		stop();
	}
	
	public void render(){
		BufferStrategy bs = this.getBufferStrategy();
		if(bs == null){
			this.createBufferStrategy(3);
			return;
		}
		
		Graphics g = bs.getDrawGraphics();
		
		g.setColor(Color.black);
		g.fillRect(0, 0, WIDTH, HEIGHT);
		
		controller.getAll().forEach(o -> o.render(g)); //non � questo a fare bottle neck
		hud.render(g);
		
		g.dispose();
		bs.show();
	}

}
