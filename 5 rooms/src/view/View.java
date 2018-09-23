package view;

import java.awt.Canvas;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.MouseListener;
import java.awt.image.BufferStrategy;
import java.awt.image.ImageObserver;

import javax.swing.JFrame;

import game.Controller;
import game.Window;
import game.KeyInput;

public class View extends Canvas implements Runnable, ViewInterface{

	public static final int WIDTH = 640, HEIGHT = WIDTH / 12 * 9;
	private static final long serialVersionUID = 6688505729253666938L;
	private static final int MILLISECONDSPERDRAW = 40;
	
	private final Controller controller;
	private final KeyInput input;
	private final GUIView gui;
	
	private Thread thread;
	private boolean running = false;

	public View (Controller controller){
		this.controller = controller;
		JFrame frame = new JFrame();
		frame.add(new Window(WIDTH, HEIGHT, "5 Rooms", this));
		gui = new GUIView();
		input = new KeyInput(controller);
		this.addKeyListener(input);
		this.addMouseMotionListener(input);
		this.addMouseListener(input);
	}

	public synchronized void start(){
		thread = new Thread(this);
		thread.start();
		running = true;
		this.requestFocus();
	}

	public synchronized void stop(){
		try{
			//thread.join();
			running = false;
		}catch(Exception e){
			e.printStackTrace();
		}
		
	}
	
	public synchronized void run(){
		
		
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
		
		controller.getAll().forEach(o -> o.render(g));
		
		g.dispose();
		bs.show();
	}
	
	public void hide(){
		this.setVisible(false);
	}
	
	public void show(){
		this.setVisible(true);
	}

	public Canvas getMainCanvas(){
		return this;
	}
	
	public GUIView GetMenu(){
		return gui;
	}
}
